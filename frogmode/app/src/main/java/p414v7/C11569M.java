package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p383r7.C10808d;

/* renamed from: v7.M */
/* loaded from: classes.dex */
public final class C11569M implements KSerializer {

    /* renamed from: a */
    public static final C11569M f49187a = new C11569M();

    /* renamed from: b */
    public static final C11568L f49188b = C11568L.f49186a;

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        throw new C10808d("'kotlin.Nothing' does not have instances");
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49188b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        AbstractC5444k.m9028h((Void) obj, "value");
        throw new C10808d("'kotlin.Nothing' cannot be serialized");
    }
}
