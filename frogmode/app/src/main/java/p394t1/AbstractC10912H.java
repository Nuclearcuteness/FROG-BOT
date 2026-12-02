package p394t1;

import android.view.ContentInfo;
import android.view.View;
import org.chromium.net.C10375b;
import p304j$.util.Objects;

/* renamed from: t1.H */
/* loaded from: classes3.dex */
public abstract class AbstractC10912H {
    /* renamed from: a */
    public static String[] m17761a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    /* renamed from: b */
    public static C10940f m17762b(View view, C10940f c10940f) {
        ContentInfo mo16637s = c10940f.f46557a.mo16637s();
        Objects.requireNonNull(mo16637s);
        ContentInfo performReceiveContent = view.performReceiveContent(mo16637s);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == mo16637s ? c10940f : new C10940f(new C10375b(performReceiveContent));
    }
}
