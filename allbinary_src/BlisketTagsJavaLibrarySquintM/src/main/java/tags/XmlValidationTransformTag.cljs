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
;; package tags

(ns XmlValidationTransformTag (:require-macros [JR]))

(JR/register 'XmlValidationTransformTag 'TransformTag '[])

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
    (TransformTag/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'XmlValidationTransformTag)] (jinit_0 o) o))

    
(defn jm_isValid_0 [this]
  (let [ l_helperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_helperClass (JR/class-name (JR/invoke this :jm_getHelper_0)))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 (JR/fget (JR/fget this :commonStrings) :IS_VALID) nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/invoke this :jm_getHelper_0) nil))
            (JR/jreturn (JR/invoke @l_result :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_setHelper_0)
            (if (XmlValidationTransformTag/jm_isValid_0 this)
                (do
                (JR/invoke-super 'TransformTag this :jm_doStartTag_0)
                (JR/jreturn (JR/fget this :EVAL_BODY_INCLUDE)))
                (do
                (JR/invoke-super 'TransformTag this :jm_doStartTag_0)
                (JR/jreturn (JR/fget this :SKIP_BODY)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'XmlValidationTransformTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'XmlValidationTransformTag "SKIP_BODY"))) :else (throw jt))))))))



