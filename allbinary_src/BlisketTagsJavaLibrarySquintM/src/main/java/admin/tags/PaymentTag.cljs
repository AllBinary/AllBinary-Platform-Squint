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
;; package admin.tags

(ns PaymentTag (:require-macros [JR]))

(JR/register 'PaymentTag 'TableTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :storeName nil)
  (JR/fdefault this :propertiesHashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (TableTag/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_setTagHelperFactory_1 (PaymentHelperFactory/jnew_0))
        (JR/invoke this :jm_setTagRequestHelperFactory_1 (PaymentHelperFactory/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PaymentTag)] (jinit_0 o) o))

    
(defn jm_setStoreName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :storeName @l_value)))
(JR/signature 'PaymentTag :jm_setStoreName_1 "Ljava/lang/String;" 'jm_setStoreName_1)

    
(defn jm_select_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (PaymentHelperFactory/jnew_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "select" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to select Payment")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "selectPayment()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_output (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke this :jm_isEnabled_0)
                (do
                (JR/fset this :propertiesHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
                (JR/invoke (JR/fget this :propertiesHashMap) :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) (JR/fget this :storeName))
                (if (some? (JR/invoke this :jm_getCommand_0))
                    (do
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'PaymentData "SELECT")) 0)
                        (do
                        (vreset! l_output (JR/invoke this :jm_select_0))
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGEXTRAOUTPUT))
                            (do
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (str (JR/s @l_output) (JR/s "<br />")))))
                        (JR/jreturn (JR/fget this :EVAL_BODY_INCLUDE)))
                        (do
                        (JR/jreturn (JR/invoke-super 'TableTag this :jm_doStartTag_0))))))))
            (JR/jreturn (JR/sget 'PaymentTag "SKIP_BODY")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'PaymentTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'PaymentTag "SKIP_BODY"))) :else (throw jt))))))))



