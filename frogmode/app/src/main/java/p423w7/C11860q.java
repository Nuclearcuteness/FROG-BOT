package p423w7;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p041E6.C0916o;
import p050F6.C1157z;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p442z0.AbstractC12295c;

/* renamed from: w7.q */
/* loaded from: classes.dex */
public final class C11860q implements SerialDescriptor {

    /* renamed from: a */
    public final C0916o f50176a;

    public C11860q(InterfaceC5040a interfaceC5040a) {
        this.f50176a = AbstractC12295c.m19507B(interfaceC5040a);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: a */
    public final int mo15774a(String str) {
        AbstractC5444k.m9028h(str, "name");
        return m19056h().mo15774a(str);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: b */
    public final String mo15775b() {
        return m19056h().mo15775b();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: c */
    public final AbstractC8970b mo15776c() {
        return m19056h().mo15776c();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: d */
    public final List mo15777d() {
        return C1157z.f3959m;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: e */
    public final int mo15778e() {
        return m19056h().mo15778e();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: f */
    public final String mo15779f(int i8) {
        return m19056h().mo15779f(i8);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: g */
    public final boolean mo15780g() {
        return false;
    }

    /* renamed from: h */
    public final SerialDescriptor m19056h() {
        return (SerialDescriptor) this.f50176a.getValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: i */
    public final boolean mo15781i() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: j */
    public final List mo15782j(int i8) {
        return m19056h().mo15782j(i8);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: k */
    public final SerialDescriptor mo15783k(int i8) {
        return m19056h().mo15783k(i8);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* renamed from: l */
    public final boolean mo15784l(int i8) {
        return m19056h().mo15784l(i8);
    }
}
