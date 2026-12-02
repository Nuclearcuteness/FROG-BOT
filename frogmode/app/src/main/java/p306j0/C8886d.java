package p306j0;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;

/* renamed from: j0.d */
/* loaded from: classes3.dex */
public final class C8886d {

    /* renamed from: a */
    public static final C8886d f37181a = new C8886d();

    /* renamed from: a */
    public final AutofillId m14750a(ViewStructure viewStructure) {
        AutofillId autofillId;
        autofillId = viewStructure.getAutofillId();
        return autofillId;
    }

    /* renamed from: b */
    public final boolean m14751b(AutofillValue autofillValue) {
        boolean isDate;
        isDate = autofillValue.isDate();
        return isDate;
    }

    /* renamed from: c */
    public final boolean m14752c(AutofillValue autofillValue) {
        boolean isList;
        isList = autofillValue.isList();
        return isList;
    }

    /* renamed from: d */
    public final boolean m14753d(AutofillValue autofillValue) {
        boolean isText;
        isText = autofillValue.isText();
        return isText;
    }

    /* renamed from: e */
    public final boolean m14754e(AutofillValue autofillValue) {
        boolean isToggle;
        isToggle = autofillValue.isToggle();
        return isToggle;
    }

    /* renamed from: f */
    public final void m14755f(ViewStructure viewStructure, String[] strArr) {
        viewStructure.setAutofillHints(strArr);
    }

    /* renamed from: g */
    public final void m14756g(ViewStructure viewStructure, AutofillId autofillId, int i8) {
        viewStructure.setAutofillId(autofillId, i8);
    }

    /* renamed from: h */
    public final void m14757h(ViewStructure viewStructure, int i8) {
        viewStructure.setAutofillType(i8);
    }

    /* renamed from: i */
    public final CharSequence m14758i(AutofillValue autofillValue) {
        CharSequence textValue;
        textValue = autofillValue.getTextValue();
        return textValue;
    }
}
