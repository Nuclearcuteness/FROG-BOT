package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.C0900B;
import p195W6.AbstractC5444k;

/* renamed from: v7.q0 */
/* loaded from: classes.dex */
public final class C11615q0 implements KSerializer {

    /* renamed from: b */
    public static final C11615q0 f49264b = new C11615q0();

    /* renamed from: a */
    public final /* synthetic */ C11571O f49265a = new C11571O();

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        this.f49265a.deserialize(decoder);
        return C0900B.f3255a;
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.f49265a.getDescriptor();
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        C0900B c0900b = (C0900B) obj;
        AbstractC5444k.m9028h(c0900b, "value");
        this.f49265a.serialize(encoder, c0900b);
    }
}
