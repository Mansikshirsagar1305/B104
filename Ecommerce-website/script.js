
let product = [
    { id: 1, title: "Mobile", price: 12345, quantity: 10, category: "Electronics" },
    { id: 2, title: "Laptop", price: 55000, quantity: 5, category: "Electronics" },
    { id: 3, title: "Headphones", price: 1500, quantity: 20, category: "Electronics" }
];

cart =[
   // {prodid:1,prod_title:"mobile",Prod_price:21313,quantity:2}
]
shippint_charges=100
discount=5
// Select HTML Elements
const renderProductsElement = document.querySelector("#renderProducts");
const titleelem = document.querySelector("#title");
const selectele = document.querySelector("#select");
const priceele = document.querySelector("#price");
const quantityele = document.querySelector("#quantity");
const addUpdateBtn = document.querySelector("#Add-And-Update");
const form = document.querySelector("form");


// Store Editing ID
let editID = null;


// 1. Save Data in LocalStorage
function saveToLocal() {

    localStorage.setItem("B104", JSON.stringify(product));

}


// 2. Get Data from LocalStorage
function getFromLocal() {

    return JSON.parse(localStorage.getItem("B104"));

}


//for cart 
function SaveCartTolocal(cartList=cart)
{
localStorage.setItem("Cart_B104",JSON.stringify(cartList))
}
function getCartFromLocal() {

    let data = JSON.parse(localStorage.getItem("Cart_B104"));

    if (!Array.isArray(data)) {
        return [];
    }

    return data;
}

// 3. Display Products
function renderproduct() {

    renderProductsElement.innerHTML = product.map((prod) => `

        <div class="col-sm-12 col-md-6 col-lg-4 mb-4">

            <div class="card h-100 shadow">

                <div class="card-body">

                    <h5 class="card-title">${prod.title}</h5>

                    <p class="card-text">
                        Price: ₹${prod.price}
                    </p>

                    <button class="btn btn-primary"
                        onclick="Editproduct(${prod.id})">
                        Edit
                    </button>

                    <button class="btn btn-danger"
                        onclick="deleteprod(${prod.id})">
                        Delete
                    </button>

                    <p class="card-text mt-2">
                        Quantity: ${prod.quantity}
                    </p>

                    <p class="card-text">
                        Category: ${prod.category}
                    </p>

                    <button class="btn btn-primary" onclick="AddToCart(${prod.id})">
                        Add to Cart
                    </button>

                </div>

            </div>

        </div>

    `).join("");

}


// 4. Delete Product
function deleteprod(ID) {

    let confirmDelete = confirm("Are you sure you want to delete this product?");

    if (confirmDelete) {

        product = product.filter((p) => p.id !== ID);

        // Reset form if deleting currently edited product
        if (editID === ID) {

            editID = null;

            form.reset();

            addUpdateBtn.textContent = "Add Product";

        }

        saveToLocal();

        renderproduct();

        alert("Product Deleted Successfully!");

    }

}


// 5. Edit Product
function Editproduct(ID) {

    // Find selected product
    let existingProduct = product.find((p) => p.id === ID);

    if (existingProduct) {

        // Store selected product ID
        editID = ID;

        // Display existing data in form
        titleelem.value = existingProduct.title;

        selectele.value = existingProduct.category;

        priceele.value = existingProduct.price;

        quantityele.value = existingProduct.quantity;

        // Change button text
        addUpdateBtn.textContent = "Update Product";

        // Scroll to form
        window.scrollTo({
            top: 0,
            behavior: "smooth"
        });

    }

}


// 6. Add / Update Product
function Addupdate(event) {

    event.preventDefault();

    // Get form values
    let title = titleelem.value.trim();

    let category = selectele.value;

    let price = Number(priceele.value);

    let quantity = Number(quantityele.value);


    // Validation
    if (
        title === "" ||
        category === "" ||
        priceele.value === "" ||
        quantityele.value === "" ||
        price <= 0 ||
        quantity < 0
    ) {

        alert("Please fill all fields correctly!");

        return;

    }


    // UPDATE EXISTING PRODUCT
    if (editID !== null) {

        let index = product.findIndex((p) => p.id === editID);

        if (index !== -1) {

            product[index].title = title;

            product[index].category = category;

            product[index].price = price;

            product[index].quantity = quantity;

        }

        alert("Product Updated Successfully!");

        // Reset edit mode
        editID = null;

        addUpdateBtn.textContent = "Add Product";

    }


    // ADD NEW PRODUCT
    else {

        let newproduct = {

            id: Date.now(),

            title: title,

            category: category,

            price: price,

            quantity: quantity

        };

        product.push(newproduct);

        alert("Product Added Successfully!");

    }


    // Save data
    saveToLocal();

    // Display updated products
    renderproduct();

    // Reset form
    form.reset();

}


// 7. Form Submit Event
form.addEventListener("submit", Addupdate);


// 8. Reset Button
const resetBtn = document.querySelector("#resetBtn");

if (resetBtn) {

    resetBtn.addEventListener("click", function () {

        editID = null;

        addUpdateBtn.textContent = "Add Product";

        form.reset();

    });

}


//addtocart
function AddToCart(ID) {

    let prodFromLocal = getFromLocal();

    let prodForCart = prodFromLocal.find((p) => p.id == ID);

    if (!prodForCart) {
        alert("Product Not Found");
        return;
    }

    if (prodForCart.quantity < 1) {
        alert("Product Not Available");
        return;
    }

    let CartFromLocal = getCartFromLocal();

    let index = CartFromLocal.findIndex(
        (p) => p.prod_id == ID
    );

    if (index == -1) {

        let payload = {
            prod_id: prodForCart.id,
            prod_title: prodForCart.title,
            prod_price: prodForCart.price,
            prod_quantity: 1
        };

        CartFromLocal.push(payload);

    } else {

        CartFromLocal[index].prod_quantity++;

    }

    SaveCartTolocal(CartFromLocal);

    alert("Product Added Successfully!");
}

// 9. Load Products from LocalStorage
window.addEventListener("DOMContentLoaded", function () {

    let prods = getFromLocal();

    if (prods !== null) {

        product = prods;

    }

    else {

        saveToLocal();

    }

    renderproduct();


    
CartFromLocal=getCartFromLocal()
document.querySelector("#cartlength").textContent=CartFromLocal.length
if(!CartFromLocal){
    SaveCartTolocal()
}

});
