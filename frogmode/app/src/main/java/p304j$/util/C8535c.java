package p304j$.util;

import java.io.Serializable;
import java.util.Comparator;
import java.util.function.Function;

/* renamed from: j$.util.c */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8535c implements Comparator, Serializable {

    /* renamed from: a */
    public final /* synthetic */ int f36447a;

    /* renamed from: b */
    public final /* synthetic */ Comparator f36448b;

    /* renamed from: c */
    public final /* synthetic */ Object f36449c;

    public /* synthetic */ C8535c(Comparator comparator, Object obj, int i8) {
        this.f36447a = i8;
        this.f36448b = comparator;
        this.f36449c = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f36447a) {
            case 0:
                int compare = this.f36448b.compare(obj, obj2);
                return compare != 0 ? compare : ((Comparator) this.f36449c).compare(obj, obj2);
            default:
                Function function = (Function) this.f36449c;
                return this.f36448b.compare(function.apply(obj), function.apply(obj2));
        }
    }
}
