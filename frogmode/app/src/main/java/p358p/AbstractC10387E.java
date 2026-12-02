package p358p;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import org.chromium.net.C10375b;
import p394t1.AbstractC10914J;
import p394t1.C10936d;
import p394t1.InterfaceC10934c;

/* renamed from: p.E */
/* loaded from: classes3.dex */
public abstract class AbstractC10387E {
    /* renamed from: a */
    public static boolean m16647a(DragEvent dragEvent, TextView textView, Activity activity) {
        InterfaceC10934c interfaceC10934c;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                interfaceC10934c = new C10375b(clipData, 3);
            } else {
                C10936d c10936d = new C10936d();
                c10936d.f46550n = clipData;
                c10936d.f46551o = 3;
                interfaceC10934c = c10936d;
            }
            AbstractC10914J.m17772f(textView, interfaceC10934c.mo16630b());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    /* renamed from: b */
    public static boolean m16648b(DragEvent dragEvent, View view, Activity activity) {
        InterfaceC10934c interfaceC10934c;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            interfaceC10934c = new C10375b(clipData, 3);
        } else {
            C10936d c10936d = new C10936d();
            c10936d.f46550n = clipData;
            c10936d.f46551o = 3;
            interfaceC10934c = c10936d;
        }
        AbstractC10914J.m17772f(view, interfaceC10934c.mo16630b());
        return true;
    }
}
