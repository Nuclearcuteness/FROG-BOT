package p414v7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p398t7.C11140d;

/* renamed from: v7.g */
/* loaded from: classes.dex */
public final class C11594g implements KSerializer {

    /* renamed from: a */
    public static final C11594g f49231a = new C11594g();

    /* renamed from: b */
    public static final C11578W f49232b = new C11578W("kotlin.Boolean", C11140d.f47422f);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return Boolean.valueOf(decoder.mo15792h());
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return f49232b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.mo15807l(((Boolean) obj).booleanValue());
    }
}
