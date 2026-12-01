;; Generated Code Do Not Modify
;; package org.allbinary.graphics.form

(ns ABCustomForm (:require-macros [JR]))

(JR/register 'ABCustomForm 'CustomScreen '[])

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

    
(defn jinit_4 [this p_title p_items p_backgroundBasicColor p_foregroundBasicColor]
  (let [ l_title (volatile! p_title) l_items (volatile! p_items) l_backgroundBasicColor (volatile! p_backgroundBasicColor) l_foregroundBasicColor (volatile! p_foregroundBasicColor)]
    (CustomScreen/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_4 [p_title p_items p_backgroundBasicColor p_foregroundBasicColor ]
  (let [o (JR/alloc 'ABCustomForm)] (jinit_4 o p_title p_items p_backgroundBasicColor p_foregroundBasicColor) o))

    
(defn jm_getAllitems_0 [this]
  (let []
        (JR/anew "Object" 1 0)))

    
(defn jm_size_0 [this]
  (let []
        0))

    
(defn jm_setSelectedIndex_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        nil))
(JR/signature 'ABCustomForm :jm_setSelectedIndex_1 "I" 'jm_setSelectedIndex_1)

    
(defn jm_getSelectedIndex_0 [this]
  (let []
        0))

    
(defn jm_deleteAll_0 [this]
  (let []
        nil))

    
(defn jm_delete_1 [this p_itemNum]
  (let [ l_itemNum (volatile! p_itemNum)]
        nil))
(JR/signature 'ABCustomForm :jm_delete_1 "I" 'jm_delete_1)

    
(defn jm_append_1 [this p_item]
  (let [ l_item (volatile! p_item)]
        (int (JR/unchecked-negate (JR/c2i 1)))))
(JR/signature 'ABCustomForm :jm_append_1 "Lorg/allbinary/graphics/form/item/ABCustomItem;" 'jm_append_1)

    
(defn jm_insert_2 [this p_itemNum p_item]
  (let [ l_itemNum (volatile! p_itemNum) l_item (volatile! p_item)]
        nil))
(JR/signature 'ABCustomForm :jm_insert_2 "ILorg/allbinary/graphics/form/item/ABCustomItem;" 'jm_insert_2)

    
(defn jm_set_2 [this p_itemNum p_item]
  (let [ l_itemNum (volatile! p_itemNum) l_item (volatile! p_item)]
        nil))
(JR/signature 'ABCustomForm :jm_set_2 "ILorg/allbinary/graphics/form/item/ABCustomItem;" 'jm_set_2)

    
(defn jm_get_1 [this p_itemNum]
  (let [ l_itemNum (volatile! p_itemNum)]
        (JR/scall 'ABCustomItem :jm_getNullInstance_0)))
(JR/signature 'ABCustomForm :jm_get_1 "I" 'jm_get_1)

    
(defn jm_getWidth_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        nil))
(JR/signature 'ABCustomForm :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_getTitle_0 [this]
  (let []
        (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))



