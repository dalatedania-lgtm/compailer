from flask import Flask, render_template, request, redirect, url_for

app = Flask(__name__)

# قاعدة بيانات مؤقتة (قائمة)
products = [
    {"id": 1, "name": "لابتوب ديل", "price": 1200, "image": "https://via.placeholder.com/300", "details": "لابتوب قوي بمعالج i7 وذاكرة 16 جيجابايت."},
    {"id": 2, "name": "هاتف سامسونج", "price": 800, "image": "https://via.placeholder.com/300", "details": "هاتف ذكي بكاميرة 108 ميجابكسل."},
    {"id": 3, "name": "سماعات لاسلكية", "price": 150, "image": "https://via.placeholder.com/300", "details": "سماعات بلوتوث مع عزل ضجيج."}
]

@app.route('/')
def index():
    return render_template('index.html', products=products, extra_feature=True)

@app.route('/add', methods=['GET', 'POST'])
def add_product():
    if request.method == 'POST':
        new_product = {
            "id": len(products) + 1,
            "name": request.form['name'],
            "price": float(request.form['price']),
            "image": request.form['image'],
            "details": request.form['details']
        }
        products.append(new_product)
        return redirect(url_for('index'))
    return render_template('add_product.html')

@app.route('/product/<int:product_id>')
def product_details(product_id):
    product = next((p for p in products if p['id'] == product_id), None)
    if product:
        return render_template('product_details.html', product=product, extra_feature=True)
    return "المنتج غير موجود", 404

@app.route('/delete/<int:product_id>', methods=['POST'])
def delete_product(product_id):
    global products
    products = [p for p in products if p['id'] != product_id]
    return redirect(url_for('index'))

if __name__ == '__main__':
    app.run(debug=True)