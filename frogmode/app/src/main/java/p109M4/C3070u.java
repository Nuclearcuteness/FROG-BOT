package p109M4;

import java.io.File;
import java.util.Comparator;
import p442z0.AbstractC12295c;

/* renamed from: M4.u */
/* loaded from: classes3.dex */
public final class C3070u implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f11057m;

    public /* synthetic */ C3070u(int i8) {
        this.f11057m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f11057m) {
        }
        return AbstractC12295c.m19535l(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
    }
}
