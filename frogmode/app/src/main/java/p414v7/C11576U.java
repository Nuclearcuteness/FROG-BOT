package p414v7;

import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5444k;

/* renamed from: v7.U */
/* loaded from: classes.dex */
public final class C11576U extends AbstractC11564H {

    /* renamed from: b */
    public final String f49207b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11576U(SerialDescriptor serialDescriptor) {
        super(serialDescriptor);
        AbstractC5444k.m9028h(serialDescriptor, "primitive");
        this.f49207b = serialDescriptor.mo15775b() + "Array";
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: b */
    public final String mo15775b() {
        return this.f49207b;
    }
}
