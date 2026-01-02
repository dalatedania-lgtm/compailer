# Flask Product Display Application
# This file demonstrates product listing functionality

from flask import Flask, render_template, request, redirect, url_for

app = Flask(__name__)

# Sample products data (image, name, price, details)
products = [
    {
        'id': 1,
        'image': '/static/images/product1.jpg',
        'name': 'Laptop Pro',
        'price': 999.99,
        'details': 'High performance laptop with 16GB RAM'
    },
    {
        'id': 2,
        'image': '/static/images/product2.jpg',
        'name': 'Wireless Mouse',
        'price': 29.99,
        'details': 'Ergonomic wireless mouse with long battery'
    },
    {
        'id': 3,
        'image': '/static/images/product3.jpg',
        'name': 'USB-C Hub',
        'price': 49.99,
        'details': 'Multi-port USB-C hub with HDMI output'
    }
]

@app.route('/')
def index():
    return render_template('products.html', products=products)

@app.route('/products')
def display_products():
    return render_template('products.html', products=products)

if __name__ == '__main__':
    app.run(debug=True)
