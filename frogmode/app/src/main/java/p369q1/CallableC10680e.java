package p369q1;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import p304j$.util.Objects;

/* renamed from: q1.e */
/* loaded from: classes3.dex */
public final class CallableC10680e implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f45498a;

    /* renamed from: b */
    public final /* synthetic */ String f45499b;

    /* renamed from: c */
    public final /* synthetic */ Context f45500c;

    /* renamed from: d */
    public final /* synthetic */ int f45501d;

    /* renamed from: e */
    public final /* synthetic */ Object f45502e;

    public /* synthetic */ CallableC10680e(String str, Context context, Object obj, int i8, int i9) {
        this.f45498a = i9;
        this.f45499b = str;
        this.f45500c = context;
        this.f45502e = obj;
        this.f45501d = i8;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i8 = this.f45501d;
        Object obj = this.f45502e;
        Context context = this.f45500c;
        String str = this.f45499b;
        switch (this.f45498a) {
            case 0:
                Object[] objArr = {(C10679d) obj};
                ArrayList arrayList = new ArrayList(1);
                Object obj2 = objArr[0];
                Objects.requireNonNull(obj2);
                arrayList.add(obj2);
                return AbstractC10683h.m17173b(str, context, Collections.unmodifiableList(arrayList), i8);
            default:
                try {
                    return AbstractC10683h.m17173b(str, context, (List) obj, i8);
                } catch (Throwable unused) {
                    return new C10682g(-3);
                }
        }
    }
}
