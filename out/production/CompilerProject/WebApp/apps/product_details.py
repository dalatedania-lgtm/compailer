# Flask Product Details Application
# This file demonstrates viewing individual product details

from flask import Flask, render_template, request, redirect, url_for

app = Flask(__name__)

# Sample products data (image, name, price, details)
products = [
    {
        'id': 1,
        'image': '/static/images/product1.jpg',
        'name': 'Laptop Pro',
        'price': 999.99,
        'details': 'High performance laptop with 16GB RAM and 512GB SSD storage'
    },
    {
        'id': 2,
        'image': '/static/images/product2.jpg',
        'name': 'Wireless Mouse',
        'price': 29.99,
        'details': 'Ergonomic wireless mouse with long battery life and precision tracking'
    },
    {
        'id': 3,
        'image': '/static/images/product3.jpg',
        'name': 'USB-C Hub',
        'price': 49.99,
        'details': 'Multi-port USB-C hub with HDMI output, SD card reader, and USB 3.0 ports'
    }
]

@app.route('/')
def index():
    return render_template('products.html', products=products)

@app.route('/product/<int:product_id>')
def product_details(product_id):
    product = None
    for p in products:
        if p['id'] == product_id:
            product = p
    
    if product is None:
        return redirect(url_for('index'))
    
    return render_template('product_details.html', product=product)

if __name__ == '__main__':
    app.run(debug=True, port=5002)
