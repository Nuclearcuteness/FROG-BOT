package p431x7;

import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p050F6.AbstractC1130L;
import p195W6.AbstractC5444k;
import p414v7.C11595g0;
import p414v7.C11601j0;
import p414v7.C11607m0;
import p414v7.C11613p0;
import p423w7.AbstractC11858o;

/* renamed from: x7.H */
/* loaded from: classes3.dex */
public abstract class AbstractC11908H {

    /* renamed from: a */
    public static final Set f50343a = AbstractC1130L.m2244W(C11601j0.f49244b, C11607m0.f49252b, C11595g0.f49234b, C11613p0.f49262b);

    /* renamed from: a */
    public static final boolean m19090a(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "<this>");
        return serialDescriptor.mo15780g() && serialDescriptor.equals(AbstractC11858o.f50173a);
    }

    /* renamed from: b */
    public static final boolean m19091b(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "<this>");
        return serialDescriptor.mo15780g() && f50343a.contains(serialDescriptor);
    }
}
