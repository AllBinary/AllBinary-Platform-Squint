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

(ns CustomLoaderHelper (:require-macros [JR]))

(JR/register 'CustomLoaderHelper nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
    nil (jinitfields this)
        nil)
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'CustomLoaderHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CustomLoaderHelper)] (jinit_0 o) o))

    
(defn jm_getWebappPath_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/scall 'URLGLOBALS :jm_getWebappPath_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_setWebappPath_1 [this p_path]
  (let [ l_path (volatile! p_path) l_urlGlobals (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_urlGlobals (AppUrlGlobals/jnew_0))
            (JR/invoke @l_urlGlobals :jm_setWebappPath_1 @l_path)
            (JR/scall 'URLGLOBALS :jm_init_1 @l_urlGlobals))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "setWebappPath()" @l_e)))) :else (throw jt)))))))
(JR/signature 'CustomLoaderHelper :jm_setWebappPath_1 "Ljava/lang/String;" 'jm_setWebappPath_1)



