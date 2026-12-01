package dena.api.data.model.persondata;

import java.util.Collection;
import java.util.List;

import com.google.common.collect.Lists;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import r01f.objectstreamer.annotations.MarshallField;
import r01f.objectstreamer.annotations.MarshallField.MarshallFieldAsXml;
import r01f.objectstreamer.annotations.MarshallType;
import r01f.util.types.collections.CollectionUtils;

@MarshallType(as = "personDataCollection")
@Accessors(prefix = "_")
public class DN00PersonDataCollection<T extends DN00IsPersonDataItem> 
  implements DN00IsPersonDataObject {
	private static final long serialVersionUID = 2750843427715085165L;
	
/////////////////////////////////////////////////////////////////////////////////////////
//	FIELDS
/////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * Data category (contact, bank account, medical, etc.)
	 */
	@MarshallField(as = "dataCategory",
				   whenXml=@MarshallFieldAsXml(attr=true))
	@Getter @Setter public DN00PersonDataCategory _dataCategory;
	/**
	 * The data items
	 */
	@MarshallField(as = "dataItems",
				   whenXml=@MarshallFieldAsXml(collectionElementName="dataItem"))
	@Getter @Setter public Collection<T> _dataItems;
/////////////////////////////////////////////////////////////////////////////////////////
//	CONSTRUCTOR
/////////////////////////////////////////////////////////////////////////////////////////	
	public DN00PersonDataCollection() {
		super();
	}
	public DN00PersonDataCollection(final DN00PersonDataCategory dataCategory,final Collection<T> dataItems) {
		super();
		_dataCategory = dataCategory;
		_dataItems = dataItems;
	}
	public DN00PersonDataCollection(final DN00PersonDataCategory dataCategory,final T... dataItems) {
		this(dataCategory,List.of(dataItems));
	}
/////////////////////////////////////////////////////////////////////////////////////////
//CONSTRUCTOR
/////////////////////////////////////////////////////////////////////////////////////////	
	public void addItem(final T dataItem) {
	  if ( CollectionUtils.isNullOrEmpty(_dataItems)) {
		  _dataItems = Lists.newArrayList();
	  }
	  _dataItems.add(dataItem);
	}
	
}
