**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Assertion |
| --- | --- | --- |
| `DisableCellFormatXLS` | Annotation | `value()` returns `true` or `false` |
| `ExcelCell` | Annotation | `value()` returns column index, `mandatoryHeader()` and `mandatoryCell()` return `true` or `false` |
| `Parser` | Parses Excel data | Returns parsed data, throws exceptions on errors |
| `Bind` | Binds Excel data to Java objects | Returns bound objects, throws exceptions on errors |

### Automated Test Plan

#### Integration/API Checks

* Verify Apache POI dependencies are correctly loaded
* Verify Excel data is correctly parsed and bound to Java objects
* Verify annotation processing for `DisableCellFormatXLS` and `ExcelCell`

#### Regression Suite

* Test parsing and binding of various Excel file formats (XLS, XLSX)
* Test annotation processing for `DisableCellFormatXLS` and `ExcelCell`
* Test exception handling for parsing and binding errors

### Manual Test Cases

#### Top User Flows

| Flow | Steps | Expected Results |
| --- | --- | --- |
| 1. Parse Excel data | 1. Create an Excel file with sample data | 2. Data is correctly parsed and stored in Java objects |
| 2. Bind Excel data to Java objects | 1. Create a Java object with `ExcelCell` annotations | 2. Data is correctly bound to Java object |
| 3. Disable cell format | 1. Annotate a field with `DisableCellFormatXLS` | 2. Cell format is ignored for that field |

### Version-Migration Focus

* Tests likely to break due to dependency/runtime version changes:
 + Apache POI dependencies (version changes may affect parsing and binding)
 + Java runtime version changes (may affect annotation processing and exception handling)
 + Changes to Java 8+ features used in the project (e.g. lambda expressions, method references)