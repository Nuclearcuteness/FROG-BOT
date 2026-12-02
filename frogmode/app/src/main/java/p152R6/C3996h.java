package p152R6;

import java.io.File;
import java.util.ArrayDeque;
import p041E6.C0907f;
import p050F6.AbstractC1133b;
import p195W6.AbstractC5444k;

/* renamed from: R6.h */
/* loaded from: classes3.dex */
public final class C3996h extends AbstractC1133b {

    /* renamed from: o */
    public final ArrayDeque f14682o;

    /* renamed from: p */
    public final /* synthetic */ C3998j f14683p;

    public C3996h(C3998j c3998j) {
        this.f14683p = c3998j;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f14682o = arrayDeque;
        if (((File) c3998j.f14686b).isDirectory()) {
            arrayDeque.push(m7138c((File) c3998j.f14686b));
        } else {
            if (!((File) c3998j.f14686b).isFile()) {
                this.f3937m = 2;
                return;
            }
            File file = (File) c3998j.f14686b;
            AbstractC5444k.m9028h(file, "rootFile");
            arrayDeque.push(new C3994f(file));
        }
    }

    @Override // p050F6.AbstractC1133b
    /* renamed from: a */
    public final void mo2238a() {
        File file;
        File mo7137a;
        while (true) {
            ArrayDeque arrayDeque = this.f14682o;
            AbstractC3997i abstractC3997i = (AbstractC3997i) arrayDeque.peek();
            if (abstractC3997i != null) {
                mo7137a = abstractC3997i.mo7137a();
                if (mo7137a != null) {
                    if (mo7137a.equals(abstractC3997i.f14684a) || !mo7137a.isDirectory()) {
                        break;
                    }
                    int size = arrayDeque.size();
                    this.f14683p.getClass();
                    if (size >= Integer.MAX_VALUE) {
                        break;
                    } else {
                        arrayDeque.push(m7138c(mo7137a));
                    }
                } else {
                    arrayDeque.pop();
                }
            } else {
                file = null;
                break;
            }
        }
        file = mo7137a;
        if (file == null) {
            this.f3937m = 2;
        } else {
            this.f3938n = file;
            this.f3937m = 1;
        }
    }

    /* renamed from: c */
    public final AbstractC3992d m7138c(File file) {
        int ordinal = ((EnumC3999k) this.f14683p.f14687c).ordinal();
        if (ordinal == 0) {
            return new C3995g(this, file);
        }
        if (ordinal == 1) {
            return new C3993e(this, file);
        }
        throw new C0907f();
    }
}
