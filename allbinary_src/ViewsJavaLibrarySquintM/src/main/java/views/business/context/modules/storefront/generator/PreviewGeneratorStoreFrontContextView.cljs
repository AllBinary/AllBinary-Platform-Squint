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
;; package views.business.context.modules.storefront.generator

(ns PreviewGeneratorStoreFrontContextView (:require-macros [JR]))

(JR/register 'PreviewGeneratorStoreFrontContextView 'GeneratorStoreFrontContextView '[])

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

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (GeneratorStoreFrontContextView/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'PreviewGeneratorStoreFrontContextView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_view_0 [this]
  (let [ l_httpTransformInfoInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_httpTransformInfoInterface (JR/invoke this :jm_getTransformInfoInterface_0))
            (JR/invoke (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :PARTIAL) (str (JR/s (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) (JR/s (JR/fget (JR/scall 'TransformInfosData :jm_getInstance_0) :PREVIEW))))
            (JR/jreturn (JR/invoke this :jm_view_1 (JR/fget (JR/scall 'TransformInfosData :jm_getInstance_0) :PREVIEW))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))



