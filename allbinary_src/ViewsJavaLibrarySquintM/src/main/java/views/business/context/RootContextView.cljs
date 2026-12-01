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
;; package views.business.context

(ns RootContextView (:require-macros [JR]))

(JR/register 'RootContextView 'HttpStoreComponentView '[TransformTemplateInterface])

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
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke @l_transformInfoInterface :jm_getName_0))) this "RootContextView()"))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'RootContextView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_view_0 [this]
  (let [ l_viewName (volatile! nil) l_componentInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "View Name: ") (JR/s (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0))) this "view()")))
            (vreset! l_viewName (JR/invoke this :jm_getName_0))
            (vreset! l_componentInterface (JR/invoke (JR/scall 'TransformFactory :jm_getInstance_0) :jm_getInstance_3 (JR/fget this :abeClientInformation) @l_viewName (JR/invoke this :jm_getTransformInfoInterface_0)))
            (JR/jreturn (JR/invoke @l_componentInterface :jm_view_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_getName_0 [this]
  (let [ l_objectConfig (volatile! nil) l_componentsVector (volatile! nil) l_transformInfoInterface (volatile! nil) l_viewName (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_objectConfig (NoTemplateTransformInfoObjectConfig/jnew_2 (JR/invoke this :jm_getTransformInfoInterface_0) (JR/invoke (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getObjectConfigInterface_0) :jm_toXmlDoc_0)))
            (vreset! l_componentsVector (JR/invoke @l_objectConfig :jm_getTransforms_0))
            (if (== (JR/invoke @l_componentsVector :jm_size_0) 0)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "Template View Not Set - No Components"))))
            (if (> (JR/invoke @l_componentsVector :jm_size_0) 1)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "To Many Root Template Views: ") (JR/s (JR/invoke @l_componentsVector :jm_size_0)))))))
            (vreset! l_transformInfoInterface (JR/invoke @l_componentsVector :jm_get_1 0))
            (vreset! l_viewName (JR/invoke @l_transformInfoInterface :jm_getName_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Root Template With View Name: ") (JR/s @l_viewName)) this "getName()")))
            (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_viewName)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "Template View Not Set - No View Name"))))
            (JR/jreturn @l_viewName))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getName()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))



