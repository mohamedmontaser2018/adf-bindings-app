# Oracle ADF – Data Bindings Showcase

A collection of focused **Oracle ADF 12c** pages that demonstrate the ADF binding layer on top of the HR schema: tables, selection, shuttles, input events and programmatic access to bindings.

![Oracle ADF](https://img.shields.io/badge/Oracle_ADF-F80000?logo=oracle&logoColor=white) ![Java](https://img.shields.io/badge/Java-007396?logo=openjdk&logoColor=white)

## Pages
| Page | Demonstrates |
|------|--------------|
| `TestBindings.jsf` | attribute, list and tree bindings in the page definition |
| `TestBindingsProg.jsf` | reading/writing bindings from a managed bean (`BindingContext`, `DCIteratorBinding`, operation bindings) |
| `TestSelectionTable.jsf` | single-row selection and current-row synchronisation |
| `TestMultiselection.jsf` | multi-row selection and iterating selected rows |
| `TestShuttle.jsf` | `af:selectManyShuttle` backed by a favourites intersection table |
| `TestEvents.jsf` | form input events, converters and date/number handling |

## Model
Entity and view objects for Departments, Employees, Favourites and Employee-Favourites; a static VO for gender LOVs; custom `EmployeesVORowImpl`.

## Run
Open `ADFBindingsApp.jws` in JDeveloper 12c, point the database connection to an HR schema and run any page.
