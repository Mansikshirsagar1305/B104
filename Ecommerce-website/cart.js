
const cartProducts = document.querySelector("#cartProducts");

const subtotalElement = document.querySelector("#subtotal");
const discountElement = document.querySelector("#discount");
const grandTotalElement = document.querySelector("#grandTotal");

const shippingCharges = 100;
const discount = 5;


// Get Cart From LocalStorage
function getCartFromLocal() {

    let data = JSON.parse(localStorage.getItem("Cart_B104"));

    return Array.isArray(data) ? data : [];

}


// Save Cart
function SaveCartTolocal(cartList) {

    localStorage.setItem("Cart_B104", JSON.stringify(cartList));

}


// Display Cart Products
function displayCart() {

    let CartFromLocal = getCartFromLocal();

    if (CartFromLocal.length === 0) {

        cartProducts.innerHTML = `
            <tr>
                <td colspan="7" class="text-center text-danger">
                    Your Cart Is Empty!
                </td>
            </tr>
        `;

        calculateTotal(0);

        return;

    }


    cartProducts.innerHTML = CartFromLocal.map((prod) => `

        <tr>

            <td>${prod.prod_id}</td>

            <td>${prod.prod_title}</td>

            <td>${prod.prod_category || "Electronics"}</td>

            <td>₹${prod.prod_price}</td>

            <td>${prod.prod_quantity}</td>

            <td>₹${prod.prod_price * prod.prod_quantity}</td>

            <td>

                <button class="btn btn-primary btn-sm"
                    onclick="editCartProduct(${prod.prod_id})">
                    Edit
                </button>

                <button class="btn btn-danger btn-sm"
                    onclick="deleteCartProduct(${prod.prod_id})">
                    Delete
                </button>

            </td>

        </tr>

    `).join("");


    // Calculate Subtotal
    let subtotal = CartFromLocal.reduce(
        (total, prod) => total + (prod.prod_price * prod.prod_quantity),
        0
    );

    calculateTotal(subtotal);

}


// Calculate Total
function calculateTotal(subtotal) {

    let discountAmount = subtotal * discount / 100;

    let grandTotal = subtotal === 0
        ? 0
        : subtotal + shippingCharges - discountAmount;

    subtotalElement.textContent = "₹" + subtotal;

    discountElement.textContent = "₹" + discountAmount;

    grandTotalElement.textContent = "₹" + grandTotal;

}


// Edit Cart Quantity
function editCartProduct(ID) {

    let CartFromLocal = getCartFromLocal();

    let index = CartFromLocal.findIndex(
        (p) => p.prod_id == ID
    );

    if (index !== -1) {

        let newQuantity = prompt(
            "Enter New Quantity:",
            CartFromLocal[index].prod_quantity
        );

        if (newQuantity === null) return;

        newQuantity = Number(newQuantity);

        if (!Number.isInteger(newQuantity) || newQuantity < 1) {

            alert("Please enter valid quantity!");

            return;

        }

        // Check available stock
        let products = JSON.parse(localStorage.getItem("B104")) || [];

        let originalProduct = products.find(
            (p) => p.id == ID
        );

        if (!originalProduct || newQuantity > originalProduct.quantity) {

            alert("Requested quantity is not available!");

            return;

        }

        CartFromLocal[index].prod_quantity = newQuantity;

        SaveCartTolocal(CartFromLocal);

        displayCart();

        alert("Quantity Updated Successfully!");

    }

}


// Delete Cart Product
function deleteCartProduct(ID) {

    let confirmDelete = confirm(
        "Are you sure you want to delete this product?"
    );

    if (confirmDelete) {

        let CartFromLocal = getCartFromLocal();

        CartFromLocal = CartFromLocal.filter(
            (p) => p.prod_id != ID
        );

        SaveCartTolocal(CartFromLocal);

        displayCart();

        alert("Product Deleted Successfully!");

    }

}


// Clear Entire Cart
function clearCart() {

    let confirmClear = confirm(
        "Are you sure you want to clear your cart?"
    );

    if (confirmClear) {

        SaveCartTolocal([]);

        displayCart();

        alert("Cart Cleared Successfully!");

    }

}


// Load Cart
window.addEventListener("DOMContentLoaded", function () {

    displayCart();

});
