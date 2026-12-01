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

(ns UserTag (:require-macros [JR]))

(JR/register 'UserTag 'TableTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :role nil)
  (JR/fdefault this :enable nil)
  this)

    
(defn jinit_0 [this]
  (let []
    (TableTag/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_setTagHelperFactory_1 (UserHelperFactory/jnew_0))
        (JR/invoke this :jm_setTagRequestHelperFactory_1 (UserHelperFactory/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserTag)] (jinit_0 o) o))

    
(defn jm_setRole_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :role @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/sget 'UserRoleData "NAME") (JR/fget this :role))))
(JR/signature 'UserTag :jm_setRole_1 "Ljava/lang/String;" 'jm_setRole_1)

    
(defn jm_setEnable_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :enable @l_value)
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENABLE) (JR/fget this :enable))))
(JR/signature 'UserTag :jm_setEnable_1 "Ljava/lang/String;" 'jm_setEnable_1)

    
(defn jm_doStartTag_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke this :jm_isEnabled_0)
                (do
                (JR/jreturn (JR/invoke-super 'TableTag this :jm_doStartTag_0))))
            (JR/jreturn (JR/sget 'UserTag "SKIP_BODY")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'UserTag "SKIP_BODY"))) :else (throw jt))))))))



