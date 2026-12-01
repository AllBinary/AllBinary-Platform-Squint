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

(ns OrderHistoryTag (:require-macros [JR]))

(JR/register 'OrderHistoryTag 'TableTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :status nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (TableTag/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_setTagHelperFactory_1 (OrderHistoryHelperFactory/jnew_0))
        (JR/invoke this :jm_setTagRequestHelperFactory_1 (OrderHistoryRequestHelperFactory/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OrderHistoryTag)] (jinit_0 o) o))

    
(defn jm_setStatus_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :status @l_value)))
(JR/signature 'OrderHistoryTag :jm_setStatus_1 "Ljava/lang/String;" 'jm_setStatus_1)

    
(defn jm_setOrderStatus_0 [this]
  (let [ l_request (volatile! nil) l_anyType (volatile! nil) l_helperClass (volatile! nil) l_methodParams (volatile! nil) l_method (volatile! nil) l_methodArgs (volatile! nil) l_result (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_request (JR/invoke (JR/fget this :pageContext) :jm_getRequest_0))
            (vreset! l_anyType (JR/invoke (OrderHistoryRequestHelperFactory/jnew_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (if (nil? (JR/fget this :status))
                (do
                (vreset! l_helperClass (JR/class-name @l_anyType))
                (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 "setOrderStatus" nil))
                (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
                (JR/jreturn @l_result))
                (do
                (vreset! l_helperClass (JR/class-name @l_anyType))
                (vreset! l_methodParams (JR/afrom "Object" 1 [(JR/class-name (JR/fget this :status))]))
                (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 "setOrderStatus" @l_methodParams))
                (vreset! l_methodArgs (JR/afrom "Object" 1 [(JR/fget this :status)]))
                (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType @l_methodArgs))
                (JR/jreturn @l_result))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to set Order Status")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "setOrderStatus()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke this :jm_isEnabled_0)
                (do
                (if (some? (JR/invoke this :jm_getCommand_0))
                    (do
                    (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/sget 'OrderHistoryData "STATUS") (JR/fget this :status))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'OrderHistoryData "SETSTATUS")) 0)
                        (do
                        (JR/invoke this :jm_setOrderStatus_0))
                        (do
                        (JR/jreturn (JR/invoke-super 'TableTag this :jm_doStartTag_0))))))))
            (JR/jreturn (JR/sget 'OrderHistoryTag "SKIP_BODY")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'OrderHistoryTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'OrderHistoryTag "SKIP_BODY"))) :else (throw jt))))))))



