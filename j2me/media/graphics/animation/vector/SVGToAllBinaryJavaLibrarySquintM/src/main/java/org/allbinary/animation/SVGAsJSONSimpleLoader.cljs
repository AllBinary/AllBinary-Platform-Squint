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
;; package org.allbinary.animation

(ns SVGAsJSONSimpleLoader (:require-macros [JR]))

(JR/register 'SVGAsJSONSimpleLoader nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (SVGAsJSONSimpleLoader/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :graphicsStrings nil)
  (JR/fdefault this :shapeTypeFactory nil)
  (JR/fdefault this :KEY_SVG nil)
  (JR/fdefault this :KEY_X1 nil)
  (JR/fdefault this :KEY_Y1 nil)
  (JR/fdefault this :KEY_X2 nil)
  (JR/fdefault this :KEY_Y2 nil)
  (JR/fdefault this :KEY_CX nil)
  (JR/fdefault this :KEY_CY nil)
  (JR/fdefault this :KEY_R nil)
  (JR/fdefault this :KEY_X nil)
  (JR/fdefault this :KEY_Y nil)
  (JR/fdefault this :ERROR_PARSE_SVG_JSON nil)
  (JR/fdefault this :ERROR_MISSING_KEY_PREFIX nil)
  (JR/fdefault this :ERROR_INVALID_NUMBER_PREFIX nil)
  (JR/fdefault this :ERROR_EXPECTED_OBJECT_PREFIX nil)
  (JR/fdefault this :EMPTY_POINTS nil)
  (JR/fdefault this :SHAPE_SEPARATOR nil)
  (JR/fdefault this :CIRCLE_SEGMENTS 0)
    (JR/fset this :graphicsStrings (JR/scall 'GraphicsStrings :jm_getInstance_0))
    (JR/fset this :shapeTypeFactory (JR/scall 'ShapeTypeFactory :jm_getInstance_0))
    (JR/fset this :KEY_SVG "svg")
    (JR/fset this :KEY_X1 "x1")
    (JR/fset this :KEY_Y1 "y1")
    (JR/fset this :KEY_X2 "x2")
    (JR/fset this :KEY_Y2 "y2")
    (JR/fset this :KEY_CX "cx")
    (JR/fset this :KEY_CY "cy")
    (JR/fset this :KEY_R "r")
    (JR/fset this :KEY_X (JR/fget (JR/scall 'PositionStrings :jm_getInstance_0) :X))
    (JR/fset this :KEY_Y (JR/fget (JR/scall 'PositionStrings :jm_getInstance_0) :Y))
    (JR/fset this :ERROR_PARSE_SVG_JSON "Unable to parse SVG JSON")
    (JR/fset this :ERROR_MISSING_KEY_PREFIX "Missing key: ")
    (JR/fset this :ERROR_INVALID_NUMBER_PREFIX "Invalid number for key: ")
    (JR/fset this :ERROR_EXPECTED_OBJECT_PREFIX "Expected object for: ")
    (JR/fset this :EMPTY_POINTS (JR/scall 'PrimitiveIntUtil :jm_getTwoDimensionalArrayInstance_0))
    (JR/fset this :SHAPE_SEPARATOR (JR/afrom "INT" 1 [1000 1000]))
    (JR/fset this :CIRCLE_SEGMENTS 16)
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'SVGAsJSONSimpleLoader)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SVGAsJSONSimpleLoader/jstatic_instance)))

    
(defn jm_load_1 [this p_svgAsJson]
  (let [ l_svgAsJson (volatile! p_svgAsJson) l_root (volatile! nil) l_svgValue (volatile! nil) l_svg (volatile! nil) l_pointVector (volatile! nil) l_objectArray (volatile! nil) l_size (volatile! nil) l_key (volatile! nil) l_value (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (if (nil? @l_svgAsJson)
            (do
            (JR/jreturn (JR/fget this :EMPTY_POINTS))))
        (try (do
            (vreset! l_root (JSONObject/jnew_1 @l_svgAsJson))
            (vreset! l_svgValue (JR/invoke @l_root :jm_opt_1 (JR/fget this :KEY_SVG)))
            (vreset! l_svg (if (nil? @l_svgValue) @l_root (JR/invoke this :jm_asObject_2 @l_svgValue (JR/fget this :KEY_SVG))))
            (vreset! l_pointVector (BasicArrayListD/jnew_0))
            (vreset! l_objectArray (JR/invoke @l_svg :jm_keysAsArray_0))
            (vreset! l_size (JR/alen @l_objectArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_key (JR/aget* @l_objectArray @l_index))
                (vreset! l_value (JR/invoke @l_svg :jm_opt_1 @l_key))
                (if (JR/invoke (JR/fget (JR/fget this :shapeTypeFactory) :KEY_LINE) :jm_equals_1 @l_key)
                    (do
                    (JR/invoke this :jm_addShapes_3 @l_pointVector @l_value (JR/fget (JR/fget this :shapeTypeFactory) :LINE)))
                    (if (JR/invoke (JR/fget this :shapeTypeFactory) :jm_equals_1 @l_key)
                    (do
                    (JR/invoke this :jm_addShapes_3 @l_pointVector @l_value (JR/fget (JR/fget this :shapeTypeFactory) :CIRCLE)))
                    (if (or (JR/invoke (JR/fget (JR/fget this :shapeTypeFactory) :KEY_RECT) :jm_equals_1 @l_key) (JR/invoke (JR/fget (JR/fget this :shapeTypeFactory) :KEY_RECTANGLE) :jm_equals_1 @l_key))
                    (do
                    (JR/invoke this :jm_addShapes_3 @l_pointVector @l_value (JR/fget (JR/fget this :shapeTypeFactory) :RECTANGLE))))))))
            (JR/jreturn (JR/invoke this :jm_toPoints_1 @l_pointVector)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'JSONException) (do (vreset! l_e je)
            (JR/jthrow (JR/jvm-new java.lang.IllegalArgumentException (JR/fget this :ERROR_PARSE_SVG_JSON) @l_e))) :else (throw jt))))))))
(JR/signature 'SVGAsJSONSimpleLoader :jm_load_1 "Ljava/lang/String;" 'jm_load_1)

    
(defn jm_addShapes_3 [this p_pointVector p_value p_shapeType]
  (let [ l_pointVector (volatile! p_pointVector) l_value (volatile! p_value) l_shapeType (volatile! p_shapeType) l_array (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (if (JR/instance-of @l_value 'JSONArray)
            (do
            (vreset! l_array @l_value)
            (vreset! l_size (JR/invoke @l_array :jm_length_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (JR/invoke this :jm_addShape_3 @l_pointVector (JR/invoke @l_array :jm_opt_1 @l_index) @l_shapeType))))
            (do
            (JR/invoke this :jm_addShape_3 @l_pointVector @l_value @l_shapeType)))))
(JR/signature 'SVGAsJSONSimpleLoader :jm_addShapes_3 "Lorg/allbinary/util/BasicArrayList;Ljava/lang/Object;Lorg/allbinary/animation/ShapeType;" 'jm_addShapes_3)

    
(defn jm_addShape_3 [this p_pointVector p_value p_shapeType]
  (let [ l_pointVector (volatile! p_pointVector) l_value (volatile! p_value) l_shapeType (volatile! p_shapeType) l_shape (volatile! nil)]
        (vreset! l_shape (JR/invoke this :jm_asObject_2 @l_value (JR/invoke @l_shapeType :jm_getName_0)))
        (if (JR/eq @l_shapeType (JR/fget (JR/fget this :shapeTypeFactory) :LINE))
            (do
            (JR/invoke this :jm_addLine_2 @l_pointVector @l_shape))
            (if (JR/eq @l_shapeType (JR/fget (JR/fget this :shapeTypeFactory) :CIRCLE))
            (do
            (JR/invoke this :jm_addCircle_2 @l_pointVector @l_shape))
            (do
            (JR/invoke this :jm_addRectangle_2 @l_pointVector @l_shape))))))
(JR/signature 'SVGAsJSONSimpleLoader :jm_addShape_3 "Lorg/allbinary/util/BasicArrayList;Ljava/lang/Object;Lorg/allbinary/animation/ShapeType;" 'jm_addShape_3)

    
(defn jm_addLine_2 [this p_pointVector p_line]
  (let [ l_pointVector (volatile! p_pointVector) l_line (volatile! p_line)]
        (JR/invoke this :jm_addPoint_3 @l_pointVector (JR/invoke this :jm_readInt_2 @l_line (JR/fget this :KEY_X1)) (JR/invoke this :jm_readInt_2 @l_line (JR/fget this :KEY_Y1)))
        (JR/invoke this :jm_addPoint_3 @l_pointVector (JR/invoke this :jm_readInt_2 @l_line (JR/fget this :KEY_X2)) (JR/invoke this :jm_readInt_2 @l_line (JR/fget this :KEY_Y2)))
        (JR/invoke this :jm_addSeparator_1 @l_pointVector)))
(JR/signature 'SVGAsJSONSimpleLoader :jm_addLine_2 "Lorg/allbinary/util/BasicArrayList;Lorg/json/me/JSONObject;" 'jm_addLine_2)

    
(defn jm_addCircle_2 [this p_pointVector p_circle]
  (let [ l_pointVector (volatile! p_pointVector) l_circle (volatile! p_circle) l_cx (volatile! nil) l_cy (volatile! nil) l_radius (volatile! nil) l_angle (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_index (volatile! nil)]
        (vreset! l_cx (JR/invoke this :jm_readInt_2 @l_circle (JR/fget this :KEY_CX)))
        (vreset! l_cy (JR/invoke this :jm_readInt_2 @l_circle (JR/fget this :KEY_CY)))
        (vreset! l_radius (JR/invoke this :jm_readInt_2 @l_circle (JR/fget this :KEY_R)))
        (do (vreset! l_index 0)
            (JR/jfor false false (<= @l_index (JR/fget this :CIRCLE_SEGMENTS)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_angle (/ (double (* (* java.lang.Math/PI 2.0) (double (JR/c2i @l_index)))) (double (JR/c2i (JR/fget this :CIRCLE_SEGMENTS)))))
            (vreset! l_x (JR/i32 (java.lang.Math/round (double (JR/add (double (JR/c2i @l_cx)) (* (java.lang.Math/cos (double @l_angle)) (double (JR/c2i @l_radius))))))))
            (vreset! l_y (JR/i32 (java.lang.Math/round (double (JR/add (double (JR/c2i @l_cy)) (* (java.lang.Math/sin (double @l_angle)) (double (JR/c2i @l_radius))))))))
            (JR/invoke this :jm_addPoint_3 @l_pointVector @l_x @l_y)))
        (JR/invoke this :jm_addSeparator_1 @l_pointVector)))
(JR/signature 'SVGAsJSONSimpleLoader :jm_addCircle_2 "Lorg/allbinary/util/BasicArrayList;Lorg/json/me/JSONObject;" 'jm_addCircle_2)

    
(defn jm_addRectangle_2 [this p_pointVector p_rectangle]
  (let [ l_pointVector (volatile! p_pointVector) l_rectangle (volatile! p_rectangle) l_x (volatile! nil) l_y (volatile! nil) l_width (volatile! nil) l_height (volatile! nil)]
        (vreset! l_x (JR/invoke this :jm_readInt_3 @l_rectangle (JR/fget this :KEY_X) 0))
        (vreset! l_y (JR/invoke this :jm_readInt_3 @l_rectangle (JR/fget this :KEY_Y) 0))
        (vreset! l_width (JR/invoke this :jm_readInt_2 @l_rectangle (JR/fget (JR/fget this :graphicsStrings) :WIDTH)))
        (vreset! l_height (JR/invoke this :jm_readInt_2 @l_rectangle (JR/fget (JR/fget this :graphicsStrings) :HEIGHT)))
        (JR/invoke this :jm_addPoint_3 @l_pointVector @l_x @l_y)
        (JR/invoke this :jm_addPoint_3 @l_pointVector (int (JR/unchecked-add @l_x @l_width)) @l_y)
        (JR/invoke this :jm_addPoint_3 @l_pointVector (int (JR/unchecked-add @l_x @l_width)) (int (JR/unchecked-add @l_y @l_height)))
        (JR/invoke this :jm_addPoint_3 @l_pointVector @l_x (int (JR/unchecked-add @l_y @l_height)))
        (JR/invoke this :jm_addPoint_3 @l_pointVector @l_x @l_y)
        (JR/invoke this :jm_addSeparator_1 @l_pointVector)))
(JR/signature 'SVGAsJSONSimpleLoader :jm_addRectangle_2 "Lorg/allbinary/util/BasicArrayList;Lorg/json/me/JSONObject;" 'jm_addRectangle_2)

    
(defn jm_addPoint_3 [this p_pointVector p_x p_y]
  (let [ l_pointVector (volatile! p_pointVector) l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke @l_pointVector :jm_add_1 (JR/afrom "INT" 1 [@l_x @l_y]))))
(JR/signature 'SVGAsJSONSimpleLoader :jm_addPoint_3 "Lorg/allbinary/util/BasicArrayList;II" 'jm_addPoint_3)

    
(defn jm_addSeparator_1 [this p_pointVector]
  (let [ l_pointVector (volatile! p_pointVector)]
        (JR/invoke @l_pointVector :jm_add_1 (JR/afrom "INT" 1 [(JR/aget* (JR/fget this :SHAPE_SEPARATOR) 0) (JR/aget* (JR/fget this :SHAPE_SEPARATOR) 1)]))))
(JR/signature 'SVGAsJSONSimpleLoader :jm_addSeparator_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_addSeparator_1)

    
(defn jm_readInt_2 [this p_anyType p_key]
  (let [ l_anyType (volatile! p_anyType) l_key (volatile! p_key) l_value (volatile! nil)]
        (vreset! l_value (JR/invoke @l_anyType :jm_get_1 @l_key))
        (if (nil? @l_value)
            (do
            (JR/jthrow (JR/jvm-new java.lang.IllegalArgumentException (str (JR/s (JR/fget this :ERROR_MISSING_KEY_PREFIX)) (JR/s @l_key))))))
        (JR/invoke this :jm_toInt_2 @l_value @l_key)))
(JR/signature 'SVGAsJSONSimpleLoader :jm_readInt_2 "Lorg/json/me/JSONObject;Ljava/lang/String;" 'jm_readInt_2)

    
(defn jm_readInt_3 [this p_anyType p_key p_defaultValue]
  (let [ l_anyType (volatile! p_anyType) l_key (volatile! p_key) l_defaultValue (volatile! p_defaultValue) l_value (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke @l_anyType :jm_has_1 @l_key)
                (do
                (vreset! l_value (JR/invoke @l_anyType :jm_get_1 @l_key))
                (JR/jreturn (JR/invoke this :jm_toInt_2 @l_value @l_key)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke @l_e :jm_printStackTrace_0)) :else (throw jt)))))
        @l_defaultValue)))
(JR/signature 'SVGAsJSONSimpleLoader :jm_readInt_3 "Lorg/json/me/JSONObject;Ljava/lang/String;I" 'jm_readInt_3)

    
(defn jm_toInt_2 [this p_value p_key]
  (let [ l_value (volatile! p_value) l_key (volatile! p_key)](JR/method
        (if (JR/instance-of @l_value java.lang.Number)
            (do
            (JR/jreturn (JR/i32 (java.lang.Math/round (double (JR/invoke @l_value :jm_doubleValue_0)))))))
        (if (string? @l_value)
            (do
            (JR/jreturn (JR/i32 (java.lang.Math/round (double (java.lang.Double/parseDouble @l_value)))))))
        (JR/jthrow (JR/jvm-new java.lang.IllegalArgumentException (str (JR/s (JR/fget this :ERROR_INVALID_NUMBER_PREFIX)) (JR/s @l_key)))))))
(JR/signature 'SVGAsJSONSimpleLoader :jm_toInt_2 "Ljava/lang/Object;Ljava/lang/String;" 'jm_toInt_2)

    
(defn jm_asObject_2 [this p_value p_name]
  (let [ l_value (volatile! p_value) l_name (volatile! p_name)](JR/method
        (if (JR/instance-of @l_value 'JSONObject)
            (do
            (JR/jreturn @l_value)))
        (JR/jthrow (JR/jvm-new java.lang.IllegalArgumentException (str (JR/s (JR/fget this :ERROR_EXPECTED_OBJECT_PREFIX)) (JR/s @l_name)))))))
(JR/signature 'SVGAsJSONSimpleLoader :jm_asObject_2 "Ljava/lang/Object;Ljava/lang/String;" 'jm_asObject_2)

    
(defn jm_toPoints_1 [this p_pointVector]
  (let [ l_pointVector (volatile! p_pointVector) l_points (volatile! nil) l_point (volatile! nil) l_index (volatile! nil)](JR/method
        (if (== (JR/invoke @l_pointVector :jm_size_0) 0)
            (do
            (JR/jreturn (JR/fget this :EMPTY_POINTS))))
        (vreset! l_points (JR/anew "INT" 2 (JR/invoke @l_pointVector :jm_size_0) 2))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_pointVector :jm_size_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_point (JR/invoke @l_pointVector :jm_get_1 @l_index))
            (JR/aset* @l_points @l_index @l_point)))
        @l_points)))
(JR/signature 'SVGAsJSONSimpleLoader :jm_toPoints_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_toPoints_1)

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args) l_svgAsJson (volatile! nil) l_points (volatile! nil) l_stringBuilder (volatile! nil) l_size (volatile! nil) l_size2 (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (vreset! l_svgAsJson (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s "{\"svg\": {\n") (JR/s "    \"rect\": {\n"))) (JR/s "        \"width\": 20,\n"))) (JR/s "        \"fill\": \"#008c00\",\n"))) (JR/s "        \"height\": 20\n"))) (JR/s "    },\n"))) (JR/s "    \"xmlns\": \"http://www.w3.org/2000/svg\",\n"))) (JR/s "    \"width\": 20,\n"))) (JR/s "    \"height\": 20\n"))) (JR/s "}}\n")))
        (vreset! l_points (JR/invoke (SVGAsJSONSimpleLoader/jm_getInstance_0) :jm_load_1 @l_svgAsJson))
        (vreset! l_stringBuilder (StringMaker/jnew_0))
        (vreset! l_size (JR/alen @l_points))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_size2 (JR/alen (JR/aget* @l_points @l_index)))
            (do (vreset! l_index2 0)
                (JR/jfor false false (< @l_index2 @l_size2) (do (JR/vinc l_index2 1 :int false))
                (JR/invoke @l_stringBuilder :jm_appendint_1 (JR/i32 (JR/aget* (JR/aget* @l_points @l_index) @l_index2)))
                (JR/invoke @l_stringBuilder :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :COMMA))))))
        (JR/println* (JR/to-string-of @l_stringBuilder))))



