# Bond Pricing Engine

A Java-based Bond Pricing Engine built using **Spring Boot** that calculates bond prices based on face value, coupon rate, market yield, maturity period, and payment frequency.

## Features

- Calculate bond prices using the discounted cash flow method.
- Support different coupon rates and market yields.
- Support multiple coupon payment frequencies.
- Validate bond input parameters.
- Handle invalid inputs with meaningful error messages.
- REST API integration.
- Unit testing with JUnit and Mockito.

## Technologies Used

- Java 21
- Spring Boot
- Maven
- REST API
- JUnit
- Mockito
- Postman
- Git and GitHub

## API Endpoint

**Calculate Bond Price**

`POST /api/bonds/price`

### Sample Request

```json
{
  "faceValue": 1000,
  "couponRate": 5,
  "marketYield": 4,
  "yearsToMaturity": 5,
  "paymentsPerYear": 2
}
```

### Sample Response

```json
{
  "bondPrice": 1044.91,
  "message": "Bond price calculated successfully"
}
```

## How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/vaddevijayalakshmi/bond-pricing-engine.git
```

2. Navigate to the project folder:

```bash
cd bond-pricing-engine
```

3. Run the application:

```bash
./mvnw spring-boot:run
```

On Windows, use:

```cmd
mvnw.cmd spring-boot:run
```

4. Test the API using Postman:

`http://localhost:8080/api/bonds/price`

## Running Tests

On Windows:

```cmd
mvnw.cmd clean test
```

## Author

**Vijaya Lakshmi Vadde**

GitHub: [vaddevijayalakshmi](https://github.com/vaddevijayalakshmi)
