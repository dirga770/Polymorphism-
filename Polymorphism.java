Shape[] shapes;

void setup() {
  size(600, 400);
  shapes = new Shape[4];

  // Polymorphism: array dari kelas induk 'Shape' berisi objek dari kelas turunan
  shapes[0] = new Circle(100, 100, 50);
  shapes[1] = new Square(200, 100, 60);
  shapes[2] = new Circle(300, 200, 40);
  shapes[3] = new Square(400, 200, 80);
}

void draw() {
  background(240);

  // Polymorphic call: memanggil method 'display()' pada masing-masing objek,
  // meskipun tipenya 'Shape'
  for (Shape s : shapes) {
    s.display();
  }
}

// Kelas induk
abstract class Shape {
  float x, y;

  Shape(float x, float y) {
    this.x = x;
    this.y = y;
  }

  // Method abstrak yang akan dioverride
  abstract void display();
}

// Kelas turunan: Circle
class Circle extends Shape {
  float radius;

  Circle(float x, float y, float radius) {
    super(x, y);
    this.radius = radius;
  }

  void display() {
    fill(100, 150, 255);
    ellipse(x, y, radius*2, radius*2);
  }
}

// Kelas turunan: Square
class Square extends Shape {
  float size;

  Square(float x, float y, float size) {
    super(x, y);
    this.size = size;
  }

  void display() {
    fill(255, 100, 100);
    rectMode(CENTER);
    rect(x, y, size, size);
  }
}
