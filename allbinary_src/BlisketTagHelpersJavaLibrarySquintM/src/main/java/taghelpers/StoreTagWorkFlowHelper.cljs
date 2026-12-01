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
;; package taghelpers

(ns StoreTagWorkFlowHelper (:require-macros [JR]))

(JR/register 'StoreTagWorkFlowHelper 'TagHelper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :storeWorkFlowInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Properties: ") (JR/s (JR/to-string-of @l_hashMap))) this "StoreTagWorkFlowHelper()")))
        (JR/fset this :storeWorkFlowInterface (JR/invoke (JR/scall 'StoreTagWorkFlowFactory :jm_getInstance_0) :jm_getInstance_3 (JR/fget this :abeClientInformation) @l_hashMap @l_pageContext)))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'StoreTagWorkFlowHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_process_0 [this]
  (let [ l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Process" this (JR/fget (JR/fget this :commonStrings) :PROCESS))))
            (JR/jreturn (JR/invoke (JR/fget this :storeWorkFlowInterface) :jm_process_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to process workflow: ")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))



