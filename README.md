# Handling Custom Parameters in Spring Controllers (Advanced Ways)

In Spring Boot (Spring MVC), if you want to inject custom parameters into controller methods — beyond things like `@RequestParam`, `@RequestBody`, etc. — you can extend the framework using the mechanisms below.

---

## 1️⃣ Using HandlerMethodArgumentResolver

### What it is  
An extension point that lets you control how a controller method parameter is created and injected.

### How it works (in a nutshell)

- You create a custom argument resolver.
- You define:
  - When it should handle a parameter.
  - How to build that parameter from the request.
- You register it in Spring configuration.
- Spring automatically calls it when matching parameters are found.

### When to use it

- Injecting current user
- Injecting tenant information
- Injecting request metadata
- Creating smart wrapper objects (pagination, feature flags, etc.)

This is the cleanest and most scalable solution.

---

## 2️⃣ Custom Annotation + Argument Resolver

### What it is  
A cleaner and more explicit version of the previous approach.

Instead of resolving purely by parameter type, you:

- Create a custom annotation (for example, `@UserParam`)
- Make the resolver trigger only when that annotation is present

### Why this is better

- More explicit
- Avoids accidental resolution
- Cleaner controller methods
- Easier to maintain in large systems

### When to use it

- When multiple parameters share the same type but have different meanings
- When you want very intentional injection behavior

This is considered best practice in large applications.

---

## 3️⃣ Extending OncePerRequestFilter

### What it is  
A Servlet-level filter that runs once per request, before the request reaches Spring MVC controllers.

### How it works (in a nutshell)

- You intercept every request.
- You extract or build your custom object.
- You attach it to the request as an attribute.
- The controller reads it using request attributes.

### When to use it

- Logging
- Correlation IDs
- Security preprocessing
- Global request transformation

This runs earlier in the lifecycle than Spring MVC components.

---

## 4️⃣ Implementing HandlerInterceptor

### What it is  
A Spring MVC-level interceptor that runs before the controller method.

### How it works (in a nutshell)

- You intercept the request before it hits the controller.
- You compute your custom object.
- You store it as a request attribute.
- The controller accesses it from the request.

### When to use it

- Authentication context injection
- Request validation
- Metrics tracking
- Multi-tenancy handling

This integrates more closely with Spring MVC than a filter.

---

# Quick Comparison

| Approach | Runs At | Best For |
|----------|----------|----------|
| HandlerMethodArgumentResolver | Parameter resolution phase | Clean object injection |
| Custom Annotation + Resolver | Parameter resolution phase | Explicit and scalable injection |
| OncePerRequestFilter | Servlet layer (very early) | Cross-cutting concerns |
| HandlerInterceptor | Spring MVC layer | Controller-related preprocessing |

---

# Mental Model

- Filter → Raw HTTP layer  
- Interceptor → Spring MVC layer  
- Argument Resolver → Controller parameter layer  

The deeper you go in the stack, the more precise and clean your parameter injection becomes.