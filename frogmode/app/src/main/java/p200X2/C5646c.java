package p200X2;

import java.util.ArrayList;
import p129P.AbstractC3489c;
import p172U1.C4664O;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;

/* renamed from: X2.c */
/* loaded from: classes3.dex */
public final class C5646c implements InterfaceC4666Q {

    /* renamed from: a */
    public final ArrayList f22553a;

    public C5646c(ArrayList arrayList) {
        this.f22553a = arrayList;
        boolean z8 = false;
        if (!arrayList.isEmpty()) {
            long j8 = ((C5645b) arrayList.get(0)).f22551b;
            int i8 = 1;
            while (true) {
                if (i8 >= arrayList.size()) {
                    break;
                }
                if (((C5645b) arrayList.get(i8)).f22550a < j8) {
                    z8 = true;
                    break;
                } else {
                    j8 = ((C5645b) arrayList.get(i8)).f22551b;
                    i8++;
                }
            }
        }
        AbstractC3489c.m6489z(!z8);
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: a */
    public final /* synthetic */ void mo7207a(C4664O c4664o) {
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: b */
    public final /* synthetic */ C4711s mo7208b() {
        return null;
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: c */
    public final /* synthetic */ byte[] mo7209c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5646c.class != obj.getClass()) {
            return false;
        }
        return this.f22553a.equals(((C5646c) obj).f22553a);
    }

    public final int hashCode() {
        return this.f22553a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.f22553a;
    }
}
