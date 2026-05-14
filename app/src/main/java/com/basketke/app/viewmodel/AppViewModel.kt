package com.basketke.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.basketke.app.data.MockData
import com.basketke.app.data.model.*
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class AppViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    private val _supermarkets = MutableStateFlow<List<Supermarket>>(emptyList())
    val supermarkets: StateFlow<List<Supermarket>> = _supermarkets.asStateFlow()

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    private val _offers = MutableStateFlow<List<Offer>>(emptyList())
    val offers: StateFlow<List<Offer>> = _offers.asStateFlow()

    private val _notifications = MutableStateFlow<List<AppNotification>>(emptyList())
    val notifications: StateFlow<List<AppNotification>> = _notifications.asStateFlow()

    init {
        fetchInitialData()
        // Listen for auth state changes to fetch user data
        auth.addAuthStateListener { firebaseAuth ->
            firebaseAuth.currentUser?.let { firebaseUser ->
                fetchUserData(firebaseUser.uid)
            } ?: run {
                _currentUser.value = null
            }
        }
    }

    private fun fetchUserData(uid: String) {
        viewModelScope.launch {
            try {
                val document = db.collection("users").document(uid).get().await()
                val user = document.toObject(User::class.java)
                _currentUser.value = user
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    private fun fetchInitialData() {
        viewModelScope.launch {
            // Using Mock Data instead of Firebase
            _supermarkets.value = MockData.SUPERMARKETS
            _products.value = MockData.PRODUCTS
            _offers.value = MockData.OFFERS
            _notifications.value = MockData.NOTIFICATIONS
        }
    }

    fun login(email: String, password: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            try {
                val result = auth.signInWithEmailAndPassword(email, password).await()
                result.user?.let { firebaseUser ->
                    val document = db.collection("users").document(firebaseUser.uid).get().await()
                    val user = document.toObject(User::class.java)
                    _currentUser.value = user
                    onSuccess()
                } ?: onError("Login failed")
            } catch (e: Exception) {
                onError(e.localizedMessage ?: "Login failed")
            }
        }
    }

    fun register(fullName: String, email: String, phone: String, password: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            try {
                val result = auth.createUserWithEmailAndPassword(email, password).await()
                result.user?.let { firebaseUser ->
                    val newUser = User(
                        uid = firebaseUser.uid,
                        fullName = fullName,
                        email = email,
                        phone = phone,
                        createdAt = System.currentTimeMillis()
                    )
                    db.collection("users").document(firebaseUser.uid).set(newUser).await()
                    _currentUser.value = newUser
                    onSuccess()
                } ?: onError("Registration failed")
            } catch (e: Exception) {
                onError(e.localizedMessage ?: "Registration failed")
            }
        }
    }

    fun logout(onSuccess: () -> Unit) {
        auth.signOut()
        _currentUser.value = null
        onSuccess()
    }

    fun triggerPriceDropNotification(product: Product, supermarket: Supermarket, oldPrice: Int, newPrice: Int) {
        val notification = AppNotification(
            id = _notifications.value.size + 1,
            title = "Price Drop Alert!",
            body = "${product.name} dropped from KSh $oldPrice to KSh $newPrice at ${supermarket.name}",
            time = "Just now",
            isUnread = true
        )
        _notifications.value = listOf(notification) + _notifications.value
    }

    private val _supermarketAccounts = MutableStateFlow(MockData.supermarketAccounts)
    val supermarketAccounts: StateFlow<List<SupermarketAccount>> = _supermarketAccounts.asStateFlow()

    private val _cart = MutableStateFlow<List<CartItem>>(emptyList())
    val cart: StateFlow<List<CartItem>> = _cart.asStateFlow()

    fun addToCart(product: Product, supermarketId: Int) {
        val currentCart = _cart.value.toMutableList()
        val existingItemIndex = currentCart.indexOfFirst { 
            it.product.id == product.id && it.supermarketId == supermarketId 
        }

        if (existingItemIndex != -1) {
            val existingItem = currentCart[existingItemIndex]
            currentCart[existingItemIndex] = existingItem.copy(quantity = existingItem.quantity + 1)
        } else {
            currentCart.add(CartItem(product, supermarketId, 1))
        }
        _cart.value = currentCart
    }

    fun removeFromCart(product: Product, supermarketId: Int) {
        val currentCart = _cart.value.toMutableList()
        currentCart.removeAll { it.product.id == product.id && it.supermarketId == supermarketId }
        _cart.value = currentCart
    }

    fun clearCart() {
        _cart.value = emptyList()
    }

    fun getCartTotal(): Int {
        return _cart.value.sumOf { item ->
            val price = item.product.prices[item.supermarketId.toString()] ?: 0
            price * item.quantity
        }
    }

    fun getCartCount(): Int {
        return _cart.value.sumOf { it.quantity }
    }

    fun getCheapestSupermarket(product: Product): Supermarket {
        val cheapestEntry = product.prices.minByOrNull { it.value }
        val supermarketId = cheapestEntry?.key?.toIntOrNull() ?: 1
        return _supermarkets.value.firstOrNull { it.id == supermarketId } ?: _supermarkets.value.first()
    }

    fun getUnreadCount(): Int {
        return _notifications.value.count { it.isUnread }
    }

    fun getTotalPoints(): Int {
        return _supermarketAccounts.value.filter { it.isConnected }.sumOf { it.points }
    }

    fun getTotalSaved(): Int {
        return _supermarketAccounts.value.filter { it.isConnected }.sumOf { it.savedAmount }
    }

    fun connectAccount(supermarketId: Int) {
        val currentAccounts = _supermarketAccounts.value.toMutableList()
        val index = currentAccounts.indexOfFirst { it.id == supermarketId }
        if (index != -1) {
            currentAccounts[index] = currentAccounts[index].copy(
                isConnected = true,
                points = (500..2000).random(),
                savedAmount = (1000..5000).random()
            )
            _supermarketAccounts.value = currentAccounts
        }
    }

    fun disconnectAccount(supermarketId: Int) {
        val currentAccounts = _supermarketAccounts.value.toMutableList()
        val index = currentAccounts.indexOfFirst { it.id == supermarketId }
        if (index != -1) {
            currentAccounts[index] = currentAccounts[index].copy(
                isConnected = false,
                points = 0,
                savedAmount = 0
            )
            _supermarketAccounts.value = currentAccounts
        }
    }

    fun formatPrice(amount: Int): String {
        return "KSh ${"%,d".format(amount)}"
    }
}
