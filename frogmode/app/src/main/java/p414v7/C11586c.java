package p414v7;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: v7.c */
/* loaded from: classes.dex */
public final class C11586c extends AbstractC11564H {

    /* renamed from: b */
    public final /* synthetic */ int f49218b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11586c(SerialDescriptor serialDescriptor, int i8) {
        super(serialDescriptor);
        this.f49218b = i8;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: b */
    public final String mo15775b() {
        switch (this.f49218b) {
            case 0:
                return "kotlin.collections.ArrayList";
            default:
                return "kotlin.collections.LinkedHashSet";
        }
    }
}
