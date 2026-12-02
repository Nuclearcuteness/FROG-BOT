package p414v7;

import java.util.List;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;

/* renamed from: v7.Y */
/* loaded from: classes.dex */
public final class C11580Y implements SerialDescriptor, InterfaceC11602k {

    /* renamed from: a */
    public final SerialDescriptor f49212a;

    /* renamed from: b */
    public final String f49213b;

    /* renamed from: c */
    public final Set f49214c;

    public C11580Y(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "original");
        this.f49212a = serialDescriptor;
        this.f49213b = serialDescriptor.mo15775b() + '?';
        this.f49214c = AbstractC11572P.m18851b(serialDescriptor);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: a */
    public final int mo15774a(String str) {
        AbstractC5444k.m9028h(str, "name");
        return this.f49212a.mo15774a(str);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: b */
    public final String mo15775b() {
        return this.f49213b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: c */
    public final AbstractC8970b mo15776c() {
        return this.f49212a.mo15776c();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: d */
    public final List mo15777d() {
        return this.f49212a.mo15777d();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: e */
    public final int mo15778e() {
        return this.f49212a.mo15778e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11580Y) {
            return AbstractC5444k.m9023c(this.f49212a, ((C11580Y) obj).f49212a);
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: f */
    public final String mo15779f(int i8) {
        return this.f49212a.mo15779f(i8);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: g */
    public final boolean mo15780g() {
        return this.f49212a.mo15780g();
    }

    @Override // p414v7.InterfaceC11602k
    /* renamed from: h */
    public final Set mo18399h() {
        return this.f49214c;
    }

    public final int hashCode() {
        return this.f49212a.hashCode() * 31;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: i */
    public final boolean mo15781i() {
        return true;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: j */
    public final List mo15782j(int i8) {
        return this.f49212a.mo15782j(i8);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: k */
    public final SerialDescriptor mo15783k(int i8) {
        return this.f49212a.mo15783k(i8);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: l */
    public final boolean mo15784l(int i8) {
        return this.f49212a.mo15784l(i8);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f49212a);
        sb.append('?');
        return sb.toString();
    }
}
