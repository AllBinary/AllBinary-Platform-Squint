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
;; package views.admin.storefront

(ns StoreFrontComponent (:require-macros [JR]))

(JR/register 'StoreFrontComponent 'HttpStoreComponentView '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :newStoreFrontInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :newStoreFrontInterface (StoreFront/jnew_1 (JR/invoke (JR/invoke this :jm_getPageContext_0) :jm_getRequest_0)))
        (if (nil? (JR/invoke (JR/fget this :newStoreFrontInterface) :jm_getName_0))
            (do
            (JR/invoke (JR/fget this :newStoreFrontInterface) :jm_setName_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getStoreName_0)))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'StoreFrontComponent)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_view_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/invoke-super 'HttpStoreComponentView this :jm_view_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))



