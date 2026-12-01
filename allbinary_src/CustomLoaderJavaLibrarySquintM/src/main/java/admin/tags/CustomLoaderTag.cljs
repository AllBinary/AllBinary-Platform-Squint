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

(ns CustomLoaderTag (:require-macros [JR]))

(JR/register 'CustomLoaderTag 'CustomTagSupport '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :command nil)
  (JR/fdefault this :webappPath nil)
  (JR/fdefault this :propertiesHashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (CustomTagSupport/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CustomLoaderTag)] (jinit_0 o) o))

    
(defn jm_setCommand_1 [this p_command]
  (let [ l_command (volatile! p_command)]
        (JR/fset this :command @l_command)))
(JR/signature 'CustomLoaderTag :jm_setCommand_1 "Ljava/lang/String;" 'jm_setCommand_1)

    
(defn jm_setWebappPath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :webappPath @l_value)))
(JR/signature 'CustomLoaderTag :jm_setWebappPath_1 "Ljava/lang/String;" 'jm_setWebappPath_1)

    
(defn jm_setCustomLoaderWebappPath_0 [this]
  (let [ l_anyType (volatile! nil) l_helperClass (volatile! nil) l_methodParams (volatile! nil) l_methodArgs (volatile! nil) l_setMethod (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_anyType (JR/invoke (CustomLoaderHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_helperClass (JR/class-name @l_anyType))
            (vreset! l_methodParams (JR/afrom "Object" 1 [(JR/class-name (JR/fget this :webappPath))]))
            (vreset! l_methodArgs (JR/afrom "Object" 1 [(JR/fget this :webappPath)]))
            (vreset! l_setMethod (JR/invoke @l_helperClass :jm_getMethod_2 "setWebappPath" @l_methodParams))
            (JR/invoke @l_setMethod :jm_invoke_2 @l_anyType @l_methodArgs))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "setCustomLoaderWebappPath()" @l_e)))) :else (throw jt)))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
            (if (some? (JR/fget this :command))
                (do
                (JR/fset this :propertiesHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
                (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'GLOBALS2 "SET")) 0)
                    (do
                    (JR/invoke this :jm_setCustomLoaderWebappPath_0)))))
            (JR/jreturn (JR/sget 'CustomLoaderTag "SKIP_BODY")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'CustomLoaderTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'CustomLoaderTag "SKIP_BODY"))) :else (throw jt))))))))



