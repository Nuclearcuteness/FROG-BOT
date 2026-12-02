package p189W0;

import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import com.google.android.gms.internal.cast.AbstractC6577C;
import p095L.AbstractC2757j;
import p350o0.C10334d;

/* renamed from: W0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC5188b {
    /* renamed from: a */
    public static final CursorAnchorInfo.Builder m8673a(CursorAnchorInfo.Builder builder, C10334d c10334d) {
        EditorBoundsInfo.Builder editorBounds;
        EditorBoundsInfo.Builder handwritingBounds;
        EditorBoundsInfo build;
        CursorAnchorInfo.Builder editorBoundsInfo;
        editorBounds = AbstractC2757j.m4947f().setEditorBounds(AbstractC6577C.m11705R(c10334d));
        handwritingBounds = editorBounds.setHandwritingBounds(AbstractC6577C.m11705R(c10334d));
        build = handwritingBounds.build();
        editorBoundsInfo = builder.setEditorBoundsInfo(build);
        return editorBoundsInfo;
    }
}
