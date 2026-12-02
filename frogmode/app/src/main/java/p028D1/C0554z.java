package p028D1;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: D1.z */
/* loaded from: classes3.dex */
public final class C0554z implements TextWatcher, SpanWatcher {

    /* renamed from: m */
    public final Object f1941m;

    /* renamed from: n */
    public final AtomicInteger f1942n = new AtomicInteger(0);

    public C0554z(Object obj) {
        this.f1941m = obj;
    }

    /* renamed from: a */
    public final void m1368a() {
        this.f1942n.incrementAndGet();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f1941m).afterTextChanged(editable);
    }

    /* renamed from: b */
    public final void m1369b() {
        this.f1942n.decrementAndGet();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        ((TextWatcher) this.f1941m).beforeTextChanged(charSequence, i8, i9, i10);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i8, int i9) {
        if (this.f1942n.get() <= 0 || !(obj instanceof C0523C)) {
            ((SpanWatcher) this.f1941m).onSpanAdded(spannable, obj, i8, i9);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i8, int i9, int i10, int i11) {
        int i12;
        int i13;
        if (this.f1942n.get() <= 0 || !(obj instanceof C0523C)) {
            if (Build.VERSION.SDK_INT < 28) {
                if (i8 > i9) {
                    i8 = 0;
                }
                if (i10 > i11) {
                    i12 = i8;
                    i13 = 0;
                    ((SpanWatcher) this.f1941m).onSpanChanged(spannable, obj, i12, i9, i13, i11);
                }
            }
            i12 = i8;
            i13 = i10;
            ((SpanWatcher) this.f1941m).onSpanChanged(spannable, obj, i12, i9, i13, i11);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i8, int i9) {
        if (this.f1942n.get() <= 0 || !(obj instanceof C0523C)) {
            ((SpanWatcher) this.f1941m).onSpanRemoved(spannable, obj, i8, i9);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        ((TextWatcher) this.f1941m).onTextChanged(charSequence, i8, i9, i10);
    }
}
