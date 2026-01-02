# Flask Product Addition Application
# This file demonstrates product addition functionality

from flask import Flask, render_template, request, redirect, url_for

app = Flask(__name__)

# Storage for products
products = []
next_id = 1

@app.route('/add', methods=['GET', 'POST'])
def add_product():
    global next_id
    
    if request.method == 'POST':
        new_product = {
            'id': next_id,
            'image': request.form.get('image', '/static/images/default.jpg'),
            'name': request.form.get('name', ''),
            'price': float(request.form.get('price', 0)),
            'details': request.form.get('details', '')
        }
        products.append(new_product)
        next_id = next_id + 1
        return redirect(url_for('show_products'))
    
    return render_template('add_product.html')

@app.route('/products')
def show_products():
    return render_template('products.html', products=products)

@app.route('/')
def index():
    return redirect(url_for('add_product'))

if __name__ == '__main__':
    app.run(debug=True, port=5001)
