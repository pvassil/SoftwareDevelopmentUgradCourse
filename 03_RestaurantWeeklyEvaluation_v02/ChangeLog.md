**September 2025 Changes**

# Removal of JavaFX
- removed all JavaFX support

# JDK update
- mv to LTS jdk 17

**September 2022 Changes**

## Package dataModel 
-------------------------
- Renaming of Order to OrderItem

## Package dataLoad 
-------------------------
- Renaming of IFullDataLoader.fullDataLoad() to performFullDataLoad()

## Package Reporting 
-------------------------
- introduced package visibility for the actual service classes

## Common fixes everywhere
-------------------------
- Fixing the order of elements inside the file
- Parameters in methods: try to replace all occurrences of ArrayList to List.
- Also: List<...> list = new ArrayList<...>(); inside the code
- Checking the parameters of methods for validity
- trying to avoid methods with a void return type, as much as possible

