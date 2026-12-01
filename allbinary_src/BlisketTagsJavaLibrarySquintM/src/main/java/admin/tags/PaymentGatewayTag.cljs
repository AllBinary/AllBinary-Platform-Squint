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

(ns PaymentGatewayTag (:require-macros [JR]))

(JR/register 'PaymentGatewayTag 'TableTag '[])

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
    (TableTag/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_setTagHelperFactory_1 (PaymentGatewayHelperFactory/jnew_0))
        (JR/invoke this :jm_setTagRequestHelperFactory_1 (PaymentGatewayHelperFactory/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PaymentGatewayTag)] (jinit_0 o) o))

    
(defn jm_process_0 [this]
  (let [ l_anyType (volatile! nil) l_helperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (PaymentGatewayHelperFactory/jnew_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_helperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 (JR/fget (JR/fget this :commonStrings) :PROCESS) nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "LicensingException" this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_output (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke this :jm_isEnabled_0)
                (do
                (if (or (or (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "AUTHORIZEORDEREVALBODYONERROR")) 0) (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "AUTHORIZEORDERANDEVALBODY")) 0)) (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "AUTHORIZEFORMEVALBODYONERROR")) 0))
                    (do
                    (vreset! l_output (JR/invoke this :jm_process_0))
                    (do
                        (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (str (JR/s @l_output) (JR/s "<br />"))))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "AUTHORIZEORDEREVALBODYONERROR")) 0)
                        (do
                        (JR/jreturn (JR/fget this :SKIP_BODY)))
                        (do
                        (JR/jreturn (JR/fget this :EVAL_BODY_INCLUDE)))))
                    (do
                    (JR/jreturn (JR/invoke-super 'TableTag this :jm_doStartTag_0))))))
            (JR/jreturn (JR/sget 'PaymentGatewayTag "SKIP_BODY")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'PaymentGatewayTag "SKIP_BODY"))) :else (throw jt))))))))



