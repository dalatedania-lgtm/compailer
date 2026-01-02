from flask import Flask, render_template, request, redirect, url_for

app = Flask(__name__)

# Mock product data – used by Jinja2 templates
PRODUCTS_DATA = [
    {'id': 1, 'name': 'Smartphone X1', 'price': 899.99,
     'details': 'OLED display, 108MP camera, long-lasting battery.',
     'image': 'product_x1.jpg'},

    {'id': 2, 'name': 'Bluetooth Headphones', 'price': 149.50,
     'details': 'Active noise cancellation, high-definition sound, comfortable design.',
     'image': 'headphone.jpg'},

    {'id': 3, 'name': 'Smart Watch P3', 'price': 299.00,
     'details': 'Fitness tracking, touch screen, water resistant.',
     'image': 'watch_p3.jpg'},
]

@app.route('/')
@app.route('/products')
def products():

    return render_template('products.html', products=PRODUCTS_DATA)

@app.route('/product/<int:product_id>')
def product_detail(product_id):

    product = next((p for p in PRODUCTS_DATA if p['id'] == product_id), None)
    if product is None:
        return render_template('base.html', content='<p class="error">Product not found.</p>')
    return render_template('product_detail.html', product=product)

@app.route('/add', methods=['GET', 'POST'])
def add_product():
    if request.method == 'POST':

        new_id = max(p['id'] for p in PRODUCTS_DATA) + 1
        new_product = {
            'id': new_id,
            'name': request.form['name'],
            'price': float(request.form['price']),
            'details': request.form['details'],
            'image': 'default.jpg'
        }
        PRODUCTS_DATA.append(new_product)
        return redirect(url_for('products'))

    return render_template('add_product.html')

@app.route('/delete/<int:product_id>')
def delete_product(product_id):
    global PRODUCTS_DATA

    PRODUCTS_DATA = [p for p in PRODUCTS_DATA if p['id'] != product_id]
    return redirect(url_for('products'))


if __name__ == '__main__':

    app.run(debug=True)