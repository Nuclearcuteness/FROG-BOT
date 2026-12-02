package p228a5;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p050F6.InterfaceC1121C;
import p129P.AbstractC3489c;
import p271f3.InterfaceC7160d;

/* renamed from: a5.h */
/* loaded from: classes3.dex */
public final class C5986h implements InterfaceC1121C, InterfaceC7160d {

    /* renamed from: m */
    public final List f23749m;

    public C5986h(int i8, List list) {
        switch (i8) {
            case 1:
                this.f23749m = list;
                break;
            default:
                this.f23749m = list;
                break;
        }
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: a */
    public int mo430a(long j8) {
        return j8 < 0 ? 0 : -1;
    }

    @Override // p050F6.InterfaceC1121C
    /* renamed from: b */
    public Object mo1050b(Object obj) {
        return (String) obj;
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: e */
    public long mo434e(int i8) {
        AbstractC3489c.m6489z(i8 == 0);
        return 0L;
    }

    @Override // p050F6.InterfaceC1121C
    /* renamed from: f */
    public Iterator mo1051f() {
        return this.f23749m.iterator();
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: m */
    public List mo442m(long j8) {
        return j8 >= 0 ? this.f23749m : Collections.EMPTY_LIST;
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: n */
    public int mo443n() {
        return 1;
    }
}
