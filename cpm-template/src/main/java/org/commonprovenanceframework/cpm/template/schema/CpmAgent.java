package org.commonprovenanceframework.cpm.template.schema;

import java.util.ArrayList;
import java.util.List;

import org.openprovenance.prov.model.Attribute;
import org.openprovenance.prov.model.QualifiedName;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import org.commonprovenanceframework.cpm.constants.CpmType;
import org.commonprovenanceframework.cpm.template.deserialization.AttributesDeserializer;
import org.commonprovenanceframework.cpm.template.serialization.AttributesSeserializer;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public abstract class CpmAgent {
  @JsonProperty(required = true)
  @JsonPropertyDescription("The identifier of the agent")
  private QualifiedName id;
  private String contactIdPid;

  @JsonDeserialize(using = AttributesDeserializer.class)
  @JsonSerialize(using = AttributesSeserializer.class)
  @JsonPropertyDescription("Other arbitrary attributes in Agent")
  private List<Attribute> attributes;

  public CpmAgent() {
  }

  public CpmAgent(QualifiedName id) {
    this.id = id;
  }

  public CpmAgent(QualifiedName id, String contactIdPid) {
    this.id = id;
    this.contactIdPid = contactIdPid;
  }

  public QualifiedName getId() {
    return id;
  }

  public void setId(QualifiedName id) {
    this.id = id;
  }

  public String getContactIdPid() {
    return contactIdPid;
  }

  public void setContactIdPid(String contactIdPid) {
    this.contactIdPid = contactIdPid;
  }

  public List<Attribute> getAttributes() {
    return this.attributes == null
        ? new ArrayList<Attribute>()
        : this.attributes;
  }

  public void setAttributes(List<Attribute> attributes) {
    this.attributes = attributes;
  }

  @JsonIgnore
  public abstract List<CpmType> getType();

}
