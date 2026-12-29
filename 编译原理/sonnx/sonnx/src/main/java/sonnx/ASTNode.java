package sonnx;

import java.util.*;

/**
 * Represents a node in the Abstract Syntax Tree
 */
public class ASTNode {
    private String nodeType;
    private List<ASTNode> children;
    private Map<String, Object> attributes;
    private Position position;

    /**
     * Creates a new AST node
     * 
     * @param nodeType The type of the node
     * @param position The position in the source code
     */
    public ASTNode(String nodeType, Position position) {
        this.nodeType = nodeType;
        this.children = new ArrayList<>();
        this.attributes = new HashMap<>();
        this.position = position;
    }

    /**
     * Creates a new AST node with default position (1,1)
     * 
     * @param nodeType The type of the node
     */
    public ASTNode(String nodeType) {
        this(nodeType, new Position(1, 1));
    }

    /**
     * Adds a child node to this node
     * 
     * @param child The child node to add
     */
    public void addChild(ASTNode child) {
        children.add(child);
    }

    /**
     * Sets an attribute for this node
     * 
     * @param key The attribute key
     * @param value The attribute value
     */
    public void setAttribute(String key, Object value) {
        attributes.put(key, value);
    }

    /**
     * Gets the node type
     * 
     * @return The node type
     */
    public String getNodeType() {
        return nodeType;
    }

    /**
     * Gets the children of this node
     * 
     * @return The list of child nodes
     */
    public List<ASTNode> getChildren() {
        return children;
    }

    /**
     * Gets the attributes of this node
     * 
     * @return The map of attributes
     */
    public Map<String, Object> getAttributes() {
        return attributes;
    }

    /**
     * Gets the position of this node
     * 
     * @return The position in the source code
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Sets the position of this node
     * 
     * @param position The position in the source code
     */
    public void setPosition(Position position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return nodeType + ": " + attributes;
    }

    /**
     * Formats the AST as a tree structure
     * 
     * @return A string representation of the tree
     */
    public String formatTree() {
        return formatTree(0, true);
    }

    /**
     * Formats the AST as a tree structure
     * 
     * @param level The indentation level
     * @param isLast Whether this is the last child of its parent
     * @return A string representation of the tree
     */
    private String formatTree(int level, boolean isLast) {
        // Calculate prefix based on level and whether this is the last child
        StringBuilder prefix = new StringBuilder();
        for (int i = 0; i < level - 1; i++) {
            prefix.append("|  ");
        }
        if (level > 0) {
            prefix.append(isLast ? "+-- " : "+-- ");
        }

        // Node representation
        StringBuilder nodeRepr = new StringBuilder(nodeType);
        if (!attributes.isEmpty()) {
            // Simplify attribute display to avoid overly long lines
            StringBuilder attrs = new StringBuilder();
            for (Map.Entry<String, Object> entry : attributes.entrySet()) {
                if (attrs.length() > 0) {
                    attrs.append(", ");
                }
                attrs.append(entry.getKey()).append("=").append(entry.getValue());
            }
            
            String attrsStr = attrs.toString();
            if (attrsStr.length() > 50) {
                attrsStr = attrsStr.substring(0, 47) + "...";
            }
            
            nodeRepr.append(": ").append(attrsStr);
        }

        StringBuilder result = new StringBuilder(prefix).append(nodeRepr).append("\n");

        // Process children
        for (int i = 0; i < children.size(); i++) {
            boolean isLastChild = (i == children.size() - 1);
            result.append(children.get(i).formatTree(level + 1, isLastChild));
        }

        return result.toString();
    }
} 