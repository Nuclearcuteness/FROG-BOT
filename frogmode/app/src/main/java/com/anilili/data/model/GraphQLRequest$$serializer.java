package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0904c;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;
import p423w7.C11839C;
import p423w7.C11869z;

@InterfaceC0904c
/* loaded from: classes.dex */
public /* synthetic */ class GraphQLRequest$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final GraphQLRequest$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        GraphQLRequest$$serializer graphQLRequest$$serializer = new GraphQLRequest$$serializer();
        INSTANCE = graphQLRequest$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.GraphQLRequest", graphQLRequest$$serializer, 2);
        c11574s.m18855m("query", false);
        c11574s.m18855m("variables", false);
        descriptor = c11574s;
    }

    private GraphQLRequest$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C11589d0.f49223a, C11839C.f50134a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final GraphQLRequest deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        C11869z c11869z = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                str = mo15789a.mo16089i(serialDescriptor, 0);
                i8 |= 1;
            } else {
                if (mo18536n != 1) {
                    throw new C10809e(mo18536n);
                }
                c11869z = (C11869z) mo15789a.mo16095u(serialDescriptor, 1, C11839C.f50134a, c11869z);
                i8 |= 2;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new GraphQLRequest(i8, str, c11869z, null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, GraphQLRequest graphQLRequest) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(graphQLRequest, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        GraphQLRequest.write$Self$app_mobileRelease(graphQLRequest, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
