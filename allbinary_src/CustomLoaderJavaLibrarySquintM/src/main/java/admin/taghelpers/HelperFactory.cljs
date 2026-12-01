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
;; package admin.taghelpers

(ns HelperFactory (:require-macros [JR]))

(JR/register 'HelperFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'HelperFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_5_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_lang_String_Ljava_lang_String_Ljava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_ [p_abeClientInformation p_factoryName p_className p_hashMap p_httpServletRequest]
  (let [this nil l_abeClientInformation (volatile! p_abeClientInformation) l_factoryName (volatile! p_factoryName) l_className (volatile! p_className) l_hashMap (volatile! p_hashMap) l_httpServletRequest (volatile! p_httpServletRequest) l_logUtil (volatile! nil) l_params (volatile! nil) l_classes (volatile! nil) l_abeFactory (volatile! nil) l_anyType (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (try (do
            (vreset! l_params (JR/anew "Object" 1 2))
            (vreset! l_classes (JR/anew "Object" 1 2))
            (vreset! l_abeFactory (JR/scall 'AbeFactory :jm_getInstance_0))
            (JR/aset* @l_classes 0 (JR/class-name @l_hashMap))
            (JR/aset* @l_classes 1 (JR/invoke @l_abeFactory :jm_getClass_2 @l_abeClientInformation "javax.servlet.http.HttpServletRequest"))
            (JR/aset* @l_params 0 @l_hashMap)
            (JR/aset* @l_params 1 @l_httpServletRequest)
            (vreset! l_anyType (JR/invoke @l_abeFactory :jm_getInstance_4 @l_abeClientInformation @l_className @l_classes @l_params))
            (JR/jreturn @l_anyType))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (vreset! l_error (str (JR/s (str (JR/s (str (JR/s "Failed To Get Instance Args: HashMap=") (JR/s (JR/to-string-of @l_hashMap)))) (JR/s " HttpServletRequest="))) (JR/s @l_httpServletRequest)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (JR/invoke @l_logUtil :jm_put_4 @l_error (str (JR/s @l_factoryName) (JR/s "->HelperFactory")) "getInstance(String, String, HashMap, PageContext)" @l_e)))
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed To Get Instance")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (JR/invoke @l_logUtil :jm_put_4 @l_error (str (JR/s @l_factoryName) (JR/s "->HelperFactory")) "getInstance(String, String, HashMap, PageContext)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

(declare jm_getInstance_5_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_lang_String_Ljava_lang_String_Ljava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_ jm_getInstance_5_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_lang_String_Ljava_lang_String_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_)
(defn jm_getInstance_5 [& jargs]
  (JR/overload "jm_getInstance_5" [["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljavax/servlet/http/HttpServletRequest;" jm_getInstance_5_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_lang_String_Ljava_lang_String_Ljava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_]["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" jm_getInstance_5_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_lang_String_Ljava_lang_String_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_]] jargs jargs))

    
(defn jm_getInstance_5_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_lang_String_Ljava_lang_String_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_ [p_abeClientInformation p_factoryName p_className p_hashMap p_pageContext]
  (let [this nil l_abeClientInformation (volatile! p_abeClientInformation) l_factoryName (volatile! p_factoryName) l_className (volatile! p_className) l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_logUtil (volatile! nil) l_params (volatile! nil) l_classes (volatile! nil) l_abeFactory (volatile! nil) l_anyType (volatile! nil) l_error (volatile! nil) l_e (volatile! nil) l_commonStrings (volatile! nil)](JR/method
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (try (do
            (vreset! l_params (JR/anew "Object" 1 2))
            (vreset! l_classes (JR/anew "Object" 1 2))
            (vreset! l_abeFactory (JR/scall 'AbeFactory :jm_getInstance_0))
            (JR/aset* @l_classes 0 (JR/class-name @l_hashMap))
            (JR/aset* @l_classes 1 (JR/invoke @l_abeFactory :jm_getClass_2 @l_abeClientInformation "javax.servlet.jsp.PageContext"))
            (JR/aset* @l_params 0 @l_hashMap)
            (JR/aset* @l_params 1 @l_pageContext)
            (vreset! l_anyType (JR/invoke @l_abeFactory :jm_getInstance_4 @l_abeClientInformation @l_className @l_classes @l_params))
            (JR/jreturn @l_anyType))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_error (str (JR/s (str (JR/s (str (JR/s "Failed To Get Instance Args: HashMap=") (JR/s (JR/to-string-of @l_hashMap)))) (JR/s " PageContext="))) (JR/s @l_pageContext)))
                (JR/invoke @l_logUtil :jm_put_4 @l_error (str (JR/s @l_factoryName) (JR/s "->HelperFactory")) "getInstance(String, String, HashMap, PageContext)" @l_e)))
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) (str (JR/s @l_factoryName) (JR/s "->HelperFactory")) "getInstance(String, String, HashMap, PageContext)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_getInstance_6 [p_abeClientInformation p_factoryName p_className p_hashMap p_specialhashMap p_pageContext]
  (let [this nil l_abeClientInformation (volatile! p_abeClientInformation) l_factoryName (volatile! p_factoryName) l_className (volatile! p_className) l_hashMap (volatile! p_hashMap) l_specialhashMap (volatile! p_specialhashMap) l_pageContext (volatile! p_pageContext) l_logUtil (volatile! nil) l_params (volatile! nil) l_classes (volatile! nil) l_abeFactory (volatile! nil) l_anyType (volatile! nil) l_error (volatile! nil) l_e (volatile! nil) l_commonStrings (volatile! nil)](JR/method
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (try (do
            (vreset! l_params (JR/anew "Object" 1 3))
            (vreset! l_classes (JR/anew "Object" 1 3))
            (vreset! l_abeFactory (JR/scall 'AbeFactory :jm_getInstance_0))
            (JR/aset* @l_classes 0 (JR/class-name @l_hashMap))
            (JR/aset* @l_classes 1 (JR/class-name @l_specialhashMap))
            (JR/aset* @l_classes 2 (JR/invoke @l_abeFactory :jm_getClass_2 @l_abeClientInformation "javax.servlet.jsp.PageContext"))
            (JR/aset* @l_params 0 @l_hashMap)
            (JR/aset* @l_params 1 @l_specialhashMap)
            (JR/aset* @l_params 2 @l_pageContext)
            (vreset! l_anyType (JR/invoke @l_abeFactory :jm_getInstance_4 @l_abeClientInformation @l_className @l_classes @l_params))
            (JR/jreturn @l_anyType))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_error (str (JR/s (str (JR/s (str (JR/s "Failed To Get Instance Args: HashMap=") (JR/s (JR/to-string-of @l_hashMap)))) (JR/s " PageContext="))) (JR/s @l_pageContext)))
                (JR/invoke @l_logUtil :jm_put_4 @l_error (str (JR/s @l_factoryName) (JR/s "->HelperFactory")) "getInstance(String, String, HashMap, PageContext)" @l_e)))
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) (str (JR/s @l_factoryName) (JR/s "->HelperFactory")) "getInstance(String, String, HashMap, PageContext)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_getInstance_3 [p_abeClientInformation p_factoryName p_className]
  (let [this nil l_abeClientInformation (volatile! p_abeClientInformation) l_factoryName (volatile! p_factoryName) l_className (volatile! p_className) l_logUtil (volatile! nil) l_anyType (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (try (do
            (vreset! l_anyType (JR/invoke (JR/scall 'AbeFactory :jm_getInstance_0) :jm_getInstance_2 @l_abeClientInformation @l_className))
            (JR/jreturn @l_anyType))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) (str (JR/s @l_factoryName) (JR/s "->HelperFactory")) "getInstance(String, String, HashMap, PageContext)" @l_e)))
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) (str (JR/s @l_factoryName) (JR/s "->HelperFactory")) "getInstance(String, String, HashMap, PageContext)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))



