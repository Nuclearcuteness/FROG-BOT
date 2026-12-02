package p375q7;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p093K6.InterfaceC2723j;
import p340m7.AbstractC10223u;

/* renamed from: q7.j */
/* loaded from: classes.dex */
public final class C10732j extends AbstractC10223u {

    /* renamed from: q */
    public final /* synthetic */ AtomicReferenceArray f45680q;

    public C10732j(long j8, C10732j c10732j, int i8) {
        super(j8, c10732j, i8);
        this.f45680q = new AtomicReferenceArray(AbstractC10731i.f45679f);
    }

    @Override // p340m7.AbstractC10223u
    /* renamed from: g */
    public final int mo14952g() {
        return AbstractC10731i.f45679f;
    }

    @Override // p340m7.AbstractC10223u
    /* renamed from: h */
    public final void mo14953h(int i8, InterfaceC2723j interfaceC2723j) {
        this.f45680q.set(i8, AbstractC10731i.f45678e);
        m16335i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f43611o + ", hashCode=" + hashCode() + ']';
    }
}
