# Document example

- **Encapsulation** keeps an object's data private. For example, `Section` keeps `numPages` private and lets other classes read it through `getNumPages()`.
- **Aggregation with one component** means a `Document` holds a reference to one `Topic` in `docTopic`. The demo creates the `Topic` separately and passes it to the `Document` constructor.
- **Aggregation with a list of components** means a `Document` can hold several `Section` objects in its `ArrayList<Section>`. The demo creates each `Section` separately and adds it with `addSection()`. See the recipee for handling lists: (i) create it; (ii) populate it with objects; (iii) iterate over it, working with one-list-member-at-a-time.
