package p304j$.util.stream;

import java.util.ArrayList;
import p304j$.util.Collection;
import p304j$.util.List;
import p304j$.util.Objects;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.D2 */
/* loaded from: classes2.dex */
public final class C8604D2 extends AbstractC8824v2 {

    /* renamed from: d */
    public ArrayList f36599d;

    @Override // p304j$.util.stream.AbstractC8734d2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f36599d = j8 >= 0 ? new ArrayList((int) j8) : new ArrayList();
    }

    @Override // p304j$.util.stream.AbstractC8734d2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
        List.EL.sort(this.f36599d, this.f36959b);
        long size = this.f36599d.size();
        InterfaceC8754h2 interfaceC8754h2 = this.f36831a;
        interfaceC8754h2.mo14467m(size);
        if (!this.f36960c) {
            ArrayList arrayList = this.f36599d;
            Objects.requireNonNull(interfaceC8754h2);
            Collection.EL.m14400a(arrayList, new C8572h(interfaceC8754h2, 6));
        } else {
            ArrayList arrayList2 = this.f36599d;
            int size2 = arrayList2.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj = arrayList2.get(i8);
                i8++;
                if (interfaceC8754h2.mo14468o()) {
                    break;
                } else {
                    interfaceC8754h2.m14499q((InterfaceC8754h2) obj);
                }
            }
        }
        interfaceC8754h2.mo14466l();
        this.f36599d = null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m14499q(Object obj) {
        this.f36599d.add(obj);
    }
}
