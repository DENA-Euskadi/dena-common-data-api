package dena.api.data.retrieve;

import dena.api.common.interop.context.DN00InteropContext;
import dena.api.common.interop.context.DN00InteropProtocol;
import dena.api.common.model.interop.response.DN00InteropResponseMessageBase;
import dena.api.data.model.DN00IsDENADataExchangedObject;
import r01f.objectstreamer.annotations.MarshallType;

/**
 * REST response envelope containing data returned by an origin.
 */
@MarshallType(as = "connectorToDataOriginDataRetrieveResponse")
public class DN00DataRetrieveResponseMessage
        extends DN00InteropResponseMessageBase<DN00DataRetrieveResponse<? extends DN00IsDENADataExchangedObject>> {

    private static final long serialVersionUID = 1L;

    /**
     * Creates an empty response envelope for deserialization.
     */
    public DN00DataRetrieveResponseMessage() {
        super();
    }

    /**
     * Creates a response envelope with its interoperability context.
     */
    public DN00DataRetrieveResponseMessage(final DN00InteropContext context, final DN00InteropProtocol protocol,
    									   final DN00DataRetrieveResponse<? extends DN00IsDENADataExchangedObject> data) {
        super(context, protocol, data);
    }

    /**
     * Creates a response envelope from its payload.
     */
    public DN00DataRetrieveResponseMessage(final DN00DataRetrieveResponse<? extends DN00IsDENADataExchangedObject> data) {
        super(data);
    }
}
