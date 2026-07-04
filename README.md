# 📘 Documentación Técnica - Tienda Virtual Android
# 📑 Índice

1. [Arquitectura del Sistema](#1-arquitectura-del-sistema)
   - [Arquitectura Hexagonal (Clean Architecture)](#11-arquitectura-hexagonal-clean-architecture)
   - [Justificación Arquitectónica](#12-justificación-arquitectónica)
   - [Flujo de Datos](#13-flujo-de-datos)

2. [Tabla de Evidencias SOLID](#2-tabla-de-evidencias-solid)
   - [SRP (Single Responsibility)](#srp)
   - [OCP (OpenClosed)](#ocp)
   - [LSP (Liskov Substitution)](#lsp)
   - [ISP (Interface Segregation)](#isp)
   - [DIP (Dependency Inversion)](#dip)

3. [Tabla de Evidencias Patrones GoF](#3-tabla-de-evidencias-patrones-gof)
   - [Patrones Creacionales](#3.1-patrones-creacionales-≥2-requeridos)
     - [Abstract Factory](#abstract-factory)
     - [Builder](#builder)
     - [Singleton](#singleton)
   - [Patrones Estructurales](#3.2-patrones-estructurales-≥2-requeridos)
     - [Adapter](#adapter)
     - [Decorator](#decorator)
     - [Facade](#facade)
   - [Patrones de Comportamiento](#3.3-patrones-de-comportamiento-≥2-requeridos)
     - [Strategy](#strategy)
     - [Observer](#observer)
     - [Command](#command)
     - [State](#state)

4. [Tabla de Evidencias GRASP](#4-tabla-de-evidencias-grasp)
   - [Expert (Experto)](#expert)
   - [Creator (Creador)](#creator)
   - [Controller (Controlador)](#controller)
   - [Low Coupling (Bajo Acoplamiento)](#low-coupling)
   - [High Cohesion (Alta Cohesión)](#high-cohesion)
   - [Polimorfismo](#polimorfismo)
   - [Pure Fabrication (Fabricación Pura)](#pure-fabrication)
   - [Indirection (Indirección)](#indirection)
   - [Protected Variations (Variaciones Protegidas)](#protected-variations)

## 1. Arquitectura del Sistema

### 1.1 Arquitectura Hexagonal (Clean Architecture)
\
┌─────────────────────────────────────────────────────────────┐
│                    PRESENTATION LAYER                       │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │  Activities  │  │  Fragments   │  │  ViewModels  │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│                   APPLICATION LAYER                         │
│  ┌──────────────────┐  ┌──────────┐  ┌──────────────┐      │
│  │    UseCases      │  │   DTOs   │  │   Mappers    │      │
│  └──────────────────┘  └──────────┘  └──────────────┘      │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│                     DOMAIN LAYER                            │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │   Entities   │  │  Interfaces  │  │    Events    │      │
│  │  (Product,   │  │(Repositories)│  │(DomainEvent) │      │
│  │   Cart,      │  │              │  │              │      │
│  │   Order)     │  │              │  │              │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└─────────────────────────────────────────────────────────────┘
                              ↓
┌─────────────────────────────────────────────────────────────┐
│                 INFRASTRUCTURE LAYER                        │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │   Room DB    │  │  API Client  │  │    DI        │      │
│  │(Persistence) │  │  (Network)   │  │  Container   │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└─────────────────────────────────────────────────────────────┘
\
### 1.2 Justificación Arquitectónica
- **Aislamiento del dominio:** Las reglas de negocio no dependen de frameworks externos  
- **Testabilidad:** Cada capa puede ser testeada independientemente  
- **Flexibilidad:** Facilita el cambio de implementaciones (Room por API REST)  
- **Mantenibilidad:** Separación clara de responsabilidades  

### 1.3 Flujo de Datos

   UI → ViewModel → UseCase → Repository (Interface) → Repository (Impl) → DataSource
                                                              ↓
                                                    Room Database / API REST
##2. Tabla de Evidencias SOLID

#### SRP

| Evidencia | Ubicación | Justificación |
|-----------|-----------|---------------|
| Product solo maneja datos de producto | domain/model/Product.java | La clase Product tiene una única razón para cambiar: modificaciones en la estructura de datos del producto |
| OrderBuilder solo construye pedidos | patterns/creational/OrderBuilder.java | Responsable únicamente de la construcción paso a paso de objetos Order |
| RoomProductRepository solo maneja persistencia local | infrastructure/persistence/RoomProductRepository.java | Única responsabilidad: operaciones CRUD en base de datos Room |

#### OCP

| Evidencia | Ubicación | Justificación |
|-----------|-----------|---------------|
| PricingStrategy permite agregar nuevas estrategias sin modificar código existente | patterns/behavioral/PricingStrategy.java | Se pueden agregar nuevas estrategias (BlackFridayPricing, BulkPricing) sin modificar PricingService |
| ProductFactory permite nuevas familias de productos | patterns/creational/ProductFactory.java | Se pueden agregar DigitalProductFactory, ServiceProductFactory sin modificar el código existente |
| OrderState permite nuevos estados de pedido | patterns/behavioral/OrderState.java | Se pueden agregar estados como RefundedState, ReturnedState sin modificar Order |

### LSP

| Evidencia | Ubicación | Justificación |
|-----------|-----------|---------------|
| Todas las implementaciones de Product son intercambiables | domain/model/Product.java | PhysicalProduct y DigitalProduct pueden usarse donde se espera Product sin romper el comportamiento |
| Todas las implementaciones de PricingStrategy cumplen el contrato | patterns/behavioral/PricingStrategy.java | StandardPricing, PremiumPricing, SeasonalPricing pueden sustituirse sin afectar al cliente |
| Todas las implementaciones de OrderState son válidas | patterns/behavioral/OrderState.java | PendingState, ProcessingState, ShippedState pueden usarse indistintamente |

### ISP

| Evidencia | Ubicación | Justificación |
|-----------|-----------|---------------|
| ProductRepository separada de OrderRepository | domain/repositories/ | Los clientes no dependen de métodos que no usan. ProductRepository solo tiene métodos de productos |
| CartObserver con métodos específicos | patterns/behavioral/CartObserver.java | Interfaz pequeña con solo 3 métodos específicos para observadores de carrito |
| ProductFactory con métodos específicos | patterns/creational/ProductFactory.java | Solo métodos para crear productos y categorías, no incluye métodos innecesarios |

### DIP

| Evidencia | Ubicación | Justificación |
|-----------|-----------|---------------|
| UseCases dependen de interfaces de repositorios, no de implementaciones | application/usecases/ | AddToCartUseCase depende de ProductRepository (interfaz), no de RoomProductRepository |
| ShopFacade depende de servicios a través del contenedor DI | patterns/structural/ShopFacade.java | No crea instancias directamente, las obtiene del ServiceContainer |
| ViewModels dependen de UseCases, no de repositorios directamente | presentation/viewmodels/ | ProductViewModel depende de GetProductsUseCase, no de ProductRepository |

## 3. Tabla de Evidencias Patrones GoF

### 3.1 Patrones Creacionales (≥2 requeridos)

#### Abstract Factory

| Implementación | Ubicación | Propósito | Código Clave |
|----------------|-----------|-----------|--------------|
| ProductFactory | patterns/creational/ProductFactory.java | Crear familias de productos relacionados (físicos/digitales) sin especificar sus clases concretas | `public interface ProductFactory { Product createProduct(String name, double price); }` |
| PhysicalProductFactory | patterns/creational/PhysicalProductFactory.java | Implementación concreta para productos físicos | `public Product createProduct(String name, double price) { return new PhysicalProduct(name, price); }` |
| DigitalProductFactory | patterns/creational/DigitalProductFactory.java | Implementación concreta para productos digitales | `public Product createProduct(String name, double price) { return new DigitalProduct(name, price); }` |

#### Builder

| Implementación | Ubicación | Propósito | Código Clave |
|----------------|-----------|-----------|--------------|
| OrderBuilder | patterns/creational/OrderBuilder.java | Construir objetos Order complejos paso a paso con validación | `public OrderBuilder withUser(User user) { order.setUser(user); return this; }` |
| OrderBuilder.build() | patterns/creational/OrderBuilder.java | Método final que valida y retorna el objeto construido | `public Order build() { validate(); return order; }` |

#### Singleton

| Implementación | Ubicación | Propósito | Código Clave |
|----------------|-----------|-----------|--------------|
| ServiceContainer | infrastructure/di/ServiceContainer.java | Punto único de acceso para el contenedor de inyección de dependencias | `public static synchronized ServiceContainer getInstance() { if (instance == null) instance = new ServiceContainer(); return instance; }` |

### 3.2 Patrones Estructurales (≥2 requeridos)

#### Adapter

| Implementación | Ubicación | Propósito | Código Clave |
|----------------|-----------|-----------|--------------|
| ProductAdapter | patterns/structural/ProductAdapter.java | Adaptar la interfaz de ExternalProductAPI a la interfaz Product del dominio | `public String getName() { JsonNode data = api.getProductData(productId); return data.get("name").asText(); }` |

#### Decorator

| Implementación | Ubicación | Propósito | Código Clave |
|----------------|-----------|-----------|--------------|
| DiscountDecorator | patterns/structural/DiscountDecorator.java | Agregar descuentos a productos dinámicamente sin modificar la clase base | `public double getPrice() { double originalPrice = super.getPrice(); return originalPrice - (originalPrice * discountPercentage / 100); }` |
| ProductDecorator | patterns/structural/ProductDecorator.java | Clase base abstracta para todos los decoradores de producto | `public abstract class ProductDecorator implements Product { protected Product decoratedProduct; }` |

#### Facade

| Implementación | Ubicación | Propósito | Código Clave |
|----------------|-----------|-----------|--------------|
| ShopFacade | patterns/structural/ShopFacade.java | Simplificar la interfaz para operaciones complejas de la tienda | `public void quickCheckout(User user, List<Product> products) { Cart cart = cartService.createCart(user); ... }` |

### 3.3 Patrones de Comportamiento (≥2 requeridos)

#### Strategy

| Implementación | Ubicación | Propósito | Código Clave |
|----------------|-----------|-----------|--------------|
| PricingStrategy | patterns/behavioral/PricingStrategy.java | Definir familia de algoritmos de precios e hacerlos intercambiables | `public interface PricingStrategy { double calculatePrice(Product product); }` |
| StandardPricing | patterns/behavioral/StandardPricing.java | Estrategia de precio estándar | `public double calculatePrice(Product product) { return product.getBasePrice(); }` |
| PremiumPricing | patterns/behavioral/PremiumPricing.java | Estrategia de precio premium (20% markup) | `public double calculatePrice(Product product) { return product.getBasePrice() * 1.2; }` |
| SeasonalPricing | patterns/behavioral/SeasonalPricing.java | Estrategia de precio seasonal (20% descuento) | `public double calculatePrice(Product product) { return product.getBasePrice() * 0.8; }` |

#### Observer

| Implementación | Ubicación | Propósito | Código Clave |
|----------------|-----------|-----------|--------------|
| CartObserver | patterns/behavioral/CartObserver.java | Notificar a múltiples observadores cuando cambia el carrito | `public interface CartObserver { void onProductAdded(Product product); }` |
| Cart (Sujeto) | domain/model/Cart.java | Mantiene lista de observadores y notifica cambios | `private void notifyProductAdded(Product product) { for (CartObserver observer : observers) observer.onProductAdded(product); }` |

#### Command

| Implementación | Ubicación | Propósito | Código Clave |
|----------------|-----------|-----------|--------------|
| AddToCartCommand | patterns/behavioral/AddToCartCommand.java | Encapsular operaciones de carrito con soporte para undo/redo | `public void execute() { cart.addProduct(product); } public void undo() { cart.removeProduct(product); }` |

#### State 

| Implementación | Ubicación | Propósito | Código Clave |
|----------------|-----------|-----------|--------------|
| OrderState | patterns/behavioral/OrderState.java | Permitir que un pedido modifique su comportamiento cuando cambia su estado interno | `public interface OrderState { void process(Order order); void cancel(Order order); }` |
| PendingState | patterns/behavioral/PendingState.java | Estado inicial del pedido | `public void process(Order order) { order.setState(new ProcessingState()); }` |
| ProcessingState | patterns/behavioral/ProcessingState.java | Estado de procesamiento del pedido | `public void ship(Order order) { order.setState(new ShippedState()); }` |

## 4. Tabla de Evidencias GRASP

### Expert

| Evidencia | Ubicación | Justificación | Beneficio |
|-----------|-----------|---------------|-----------|
| Cart.calculateTotal() | domain/model/Cart.java | Cart tiene la información de todos los productos y sus precios, por lo tanto es el experto para calcular el total | Alta cohesión, bajo acoplamiento. Cart no necesita consultar servicios externos |
| Order.calculateSubtotal() | domain/model/Order.java | Order tiene la lista de productos y conoce sus cantidades, es el experto para calcular subtotales | La lógica de negocio permanece en el dominio, no se dispersa en servicios |
| Product.applyDiscount(double percentage) | domain/model/Product.java | Product conoce su precio base, es el experto para aplicar descuentos | Encapsulamiento del comportamiento relacionado con los datos del producto |

### Creator

| Evidencia | Ubicación | Justificación | Beneficio |
|-----------|-----------|---------------|-----------|
| OrderBuilder crea objetos Order | patterns/creational/OrderBuilder.java | OrderBuilder tiene la información necesaria para construir Order de manera controlada | Separación de la lógica de construcción, validación centralizada |
| ProductFactory crea productos | patterns/creational/ProductFactory.java | Factory conoce los detalles de creación de diferentes tipos de productos | Desacopla la creación de objetos del código cliente |

### Controller

| Evidencia | Ubicación | Justificación | Beneficio |
|-----------|-----------|---------------|-----------|
| ShopFacade coordina operaciones complejas | patterns/structural/ShopFacade.java | ShopFacade actúa como controlador que coordina múltiples servicios para operaciones de alto nivel | Simplifica la interfaz para el cliente, centraliza la lógica de coordinación |
| CheckoutUseCase orquesta el proceso de checkout | application/usecases/CheckoutUseCase.java | UseCase coordina validación, cálculo de precios, creación de orden y procesamiento de pago | Separa la lógica de aplicación del dominio y la presentación |

### Low Coupling

| Evidencia | Ubicación | Justificación | Beneficio |
|-----------|-----------|---------------|-----------|
| Dependencias a través de interfaces | domain/repositories/ | Las capas dependen de interfaces (ProductRepository) no de implementaciones concretas (RoomProductRepository) | Facilita el cambio de implementaciones, mejora la testabilidad |
| Inyección de dependencias | infrastructure/di/ServiceContainer.java | Las clases no crean sus dependencias, las reciben a través del contenedor | Reduce el acoplamiento entre clases, facilita el testing con mocks |

### High Cohesion

| Evidencia | Ubicación | Justificación | Beneficio |
|-----------|-----------|---------------|-----------|
| Clases de dominio enfocadas | domain/model/ | Product solo maneja datos de producto, Cart solo maneja items del carrito, Order solo maneja pedidos | Cada clase tiene una responsabilidad clara y bien definida |
| Servicios especializados | domain/services/ | PricingService solo calcula precios, InventoryService solo maneja inventario | Cada servicio tiene una única responsabilidad bien definida |

### Polimorfismo

| Evidencia | Ubicación | Justificación | Beneficio |
|-----------|-----------|---------------|-----------|
| PricingStrategy con múltiples implementaciones | patterns/behavioral/PricingStrategy.java | Diferentes estrategias de precios implementan la misma interfaz, permitiendo comportamiento polimórfico | Elimina condicionales, facilita agregar nuevas estrategias |
| OrderState con múltiples estados | patterns/behavioral/OrderState.java | Diferentes estados implementan la misma interfaz, el pedido delega comportamiento al estado actual | Elimina switch/if-else para manejo de estados, facilita agregar nuevos estados |

### Pure Fabrication

| Evidencia | Ubicación | Justificación | Beneficio |
|-----------|-----------|---------------|-----------|
| ServiceContainer | infrastructure/di/ServiceContainer.java | Clase artificial creada para manejar la inyección de dependencias, no representa un concepto del dominio | Centraliza la gestión de dependencias, facilita el testing |
| ValidatorTemplate | validation/ValidatorTemplate.java | Clase artificial creada para proporcionar un framework de validación reutilizable | Separa la lógica de validación del dominio, proporciona extensibilidad |

### Indirection

| Evidencia | Ubicación | Justificación | Beneficio |
|-----------|-----------|---------------|-----------|
| ProductRepository (interfaz) | domain/repositories/ProductRepository.java | La interfaz actúa como intermediario entre el dominio y las implementaciones de persistencia | Desacopla el dominio de los detalles de implementación de persistencia |
| ServiceContainer | infrastructure/di/ServiceContainer.java | Actúa como intermediario para la resolución de dependencias | Las clases no conocen las implementaciones concretas de sus dependencias |

### Protected Variations

| Evidencia | Ubicación | Justificación | Beneficio |
|-----------|-----------|---------------|-----------|
| PricingStrategy protege de cambios en algoritmos de precios | patterns/behavioral/PricingStrategy.java | La interfaz Strategy protege el código cliente de cambios en los algoritmos de cálculo de precios | Se pueden agregar/modificar estrategias sin afectar al código que las usa |
| ProductFactory protege de cambios en creación de productos | patterns/creational/ProductFactory.java | La factory protege el código cliente de cambios en cómo se crean los productos | Se pueden agregar nuevos tipos de productos sin afectar al código que los crea |
