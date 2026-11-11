package dena.api.data.retrieve;

import dena.api.common.interop.context.DN00InteropContext;
import dena.api.common.interop.context.DN00InteropProtocol;
import dena.api.common.model.interop.request.DN00InteropRequestMessageBase;
import dena.api.common.model.oids.consent.DN00ConsentOIDs.DN00ConsentOID;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * REST request envelope for retrieving interoperable data.
 */
@MarshallType(as = "dataRetrieveRequestMessage")
public class DN00DataRetrieveRequestMessage 
		extends DN00InteropRequestMessageBase<DN00DataRetrieveRequest> {

	private static final long serialVersionUID = -688360098242320872L;

	/**
     * Creates an empty request envelope for deserialization.
     */
    public DN00DataRetrieveRequestMessage() {
        super();
    }

    /**
     * Creates a request envelope with its interoperability context and consent.
     */
    public DN00DataRetrieveRequestMessage(final DN00InteropContext context, 
    									  final DN00InteropProtocol protocol,
            							  final DN00DataRetrieveRequest data, final DN00ConsentOID consentOid) {
        super(context, protocol, data, consentOid);
    }

    /**
     * Creates a request envelope from its payload.
     */
    public DN00DataRetrieveRequestMessage(final DN00DataRetrieveRequest data) {
        super(data);
    }
}
