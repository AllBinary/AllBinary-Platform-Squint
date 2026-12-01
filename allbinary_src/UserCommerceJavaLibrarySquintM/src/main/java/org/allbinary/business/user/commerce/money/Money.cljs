;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.business.user.commerce.money

(ns Money (:require-macros [JR]))

(JR/register 'Money nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :units nil)
  (JR/fdefault this :DEFAULT_CURRENCY nil)
    (JR/fset this :DEFAULT_CURRENCY "USD")
  this)

    
(defn jinit_1_oLorg_allbinary_business_user_commerce_money_Money_ [this p_money]
  (let [ l_money (volatile! p_money)]
    nil (jinitfields this)
        (JR/fset this :units (long (JR/invoke @l_money :jm_getUnits_0))))
  this)

(declare jinit_1_oLorg_allbinary_business_user_commerce_money_Money_ jinit_1_oLjava_lang_String_ jinit_1_oJ)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/allbinary/business/user/commerce/money/Money;" jinit_1_oLorg_allbinary_business_user_commerce_money_Money_]["Ljava/lang/String;" jinit_1_oLjava_lang_String_]["J" jinit_1_oJ]] (rest jargs) jargs))

(defn jnew_1 [p_money ]
  (let [o (JR/alloc 'Money)] (jinit_1 o p_money) o))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :units (long 0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'Money)] (jinit_0 o) o))

    
(defn jinit_1_oLjava_lang_String_ [this p_usDollarStr]
  (let [ l_usDollarStr (volatile! p_usDollarStr)]
    nil (jinitfields this)
        (if (and (some? @l_usDollarStr) (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isNumber_1 @l_usDollarStr))
            (do
            (JR/fset this :units (long (JR/invoke this :jm_convertUsdToUnits_1 @l_usDollarStr))))))
  this)

    
(defn jinit_1_oJ [this p_units]
  (let [ l_units (volatile! p_units)]
    nil (jinitfields this)
        (JR/fset this :units (long @l_units)))
  this)

    
(defn jm_isValid_0 [this]
  (let []
        (if (and (and (some? (JR/fget this :units)) (> (JR/invoke (JR/fget this :units) :jm_longValue_0) 0)) (< (JR/invoke (JR/fget this :units) :jm_longValue_0) java.lang.Long/MAX_VALUE))
            (do
            true)
            (do
            false))))

    
(defn jm_add_1_oLorg_allbinary_business_user_commerce_money_Money_ [this p_moreMoney]
  (let [ l_moreMoney (volatile! p_moreMoney)]
        (JR/invoke this :jm_add_1 (JR/to-string-of @l_moreMoney))))
(JR/signature 'Money :jm_add_1 "Lorg/allbinary/business/user/commerce/money/Money;" 'jm_add_1_oLorg_allbinary_business_user_commerce_money_Money_)

(declare jm_add_1_oLorg_allbinary_business_user_commerce_money_Money_ jm_add_1_oLjava_lang_String_)
(defn jm_add_1 [& jargs]
  (JR/overload "jm_add_1" [["Lorg/allbinary/business/user/commerce/money/Money;" jm_add_1_oLorg_allbinary_business_user_commerce_money_Money_]["Ljava/lang/String;" jm_add_1_oLjava_lang_String_]] (rest jargs) jargs))

    
(defn jm_add_1_oLjava_lang_String_ [this p_usDollarStr]
  (let [ l_usDollarStr (volatile! p_usDollarStr)]
        (JR/fset this :units (long (JR/unchecked-add (JR/invoke (JR/fget this :units) :jm_longValue_0) (JR/invoke this :jm_convertUsdToUnits_1 @l_usDollarStr))))))
(JR/signature 'Money :jm_add_1 "Ljava/lang/String;" 'jm_add_1_oLjava_lang_String_)

    
(defn jm_subtract_1 [this p_usDollarStr]
  (let [ l_usDollarStr (volatile! p_usDollarStr)]
        (JR/fset this :units (long (JR/unchecked-subtract (JR/invoke (JR/fget this :units) :jm_longValue_0) (JR/invoke this :jm_convertUsdToUnits_1 @l_usDollarStr))))))
(JR/signature 'Money :jm_subtract_1 "Ljava/lang/String;" 'jm_subtract_1)

    
(defn jm_multiply_1_oLjava_lang_Float_ [this p_multiplier]
  (let [ l_multiplier (volatile! p_multiplier)]
        (JR/fset this :units (long (JR/invoke (double (* (JR/f32 (JR/invoke (JR/fget this :units) :jm_longValue_0)) (JR/invoke @l_multiplier :jm_floatValue_0))) :jm_longValue_0)))))
(JR/signature 'Money :jm_multiply_1 "Ljava/lang/Float;" 'jm_multiply_1_oLjava_lang_Float_)

(declare jm_multiply_1_oLjava_lang_Float_ jm_multiply_1_oI)
(defn jm_multiply_1 [& jargs]
  (JR/overload "jm_multiply_1" [["Ljava/lang/Float;" jm_multiply_1_oLjava_lang_Float_]["I" jm_multiply_1_oI]] (rest jargs) jargs))

    
(defn jm_multiply_1_oI [this p_multiplier]
  (let [ l_multiplier (volatile! p_multiplier)]
        (JR/fset this :units (long (JR/unchecked-multiply (JR/invoke (JR/fget this :units) :jm_longValue_0) @l_multiplier)))))
(JR/signature 'Money :jm_multiply_1 "I" 'jm_multiply_1_oI)

    
(defn jm_convertUnitsTo_1 [this p_currency]
  (let [ l_currency (volatile! p_currency) l_stringBuffer (volatile! nil) l_dollar (volatile! nil) l_cents (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (if (== (JR/invoke @l_currency :jm_compareTo_1 (JR/fget this :DEFAULT_CURRENCY)) 0)
            (do
            (vreset! l_dollar (JR/ldiv (JR/invoke (JR/fget this :units) :jm_longValue_0) 100))
            (vreset! l_cents (JR/unchecked-subtract (JR/invoke (JR/fget this :units) :jm_longValue_0) (JR/unchecked-multiply @l_dollar 100)))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (long @l_dollar)))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP))
            (if (< @l_cents 10)
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (long @l_cents)))))
        (JR/to-string-of @l_stringBuffer)))
(JR/signature 'Money :jm_convertUnitsTo_1 "Ljava/lang/String;" 'jm_convertUnitsTo_1)

    
(defn jm_convertUsdToUnits_1 [this p_usDollarStr]
  (let [ l_usDollarStr (volatile! p_usDollarStr) l_localUnit (volatile! nil) l_index (volatile! nil) l_stringUtil (volatile! nil) l_dollarStr (volatile! nil) l_centsStr (volatile! nil)]
        (vreset! l_localUnit 0)
        (vreset! l_index (JR/invoke @l_usDollarStr :jm_indexOf_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP)))
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_dollarStr (JR/fget @l_stringUtil :EMPTY_STRING))
        (vreset! l_centsStr (JR/fget @l_stringUtil :EMPTY_STRING))
        (if (< @l_index 1)
            (do
            (vreset! l_dollarStr (JR/new-string @l_usDollarStr))
            (vreset! l_centsStr "00"))
            (do
            (vreset! l_dollarStr (JR/new-string (JR/invoke @l_usDollarStr :jm_substring_2 0 @l_index)))
            (vreset! l_centsStr (JR/new-string (JR/invoke @l_usDollarStr :jm_substring_1 (int (JR/unchecked-add @l_index 1)))))))
        (vreset! l_localUnit (JR/invoke (long (JR/unchecked-multiply (JR/invoke (long @l_dollarStr) :jm_longValue_0) 100)) :jm_longValue_0))
        (vreset! l_localUnit (JR/unchecked-add @l_localUnit (JR/invoke (long @l_centsStr) :jm_longValue_0)))
        @l_localUnit))
(JR/signature 'Money :jm_convertUsdToUnits_1 "Ljava/lang/String;" 'jm_convertUsdToUnits_1)

    
(defn jm_getUnits_0 [this]
  (let []
        (JR/invoke (JR/fget this :units) :jm_longValue_0)))

    
(defn jm_getUnitsLong_0 [this]
  (let []
        (JR/fget this :units)))

    
(defn jm_toString_0 [this]
  (let []
        (JR/new-string (JR/invoke this :jm_convertUnitsTo_1 (JR/fget this :DEFAULT_CURRENCY)))))



